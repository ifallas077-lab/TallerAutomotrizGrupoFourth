package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import modelo.Cliente;
import modelo.Mecanico;
import modelo.OrdenServicio;
import modelo.Repuesto;
import modelo.Servicio;
import modelo.Vehiculo;

/**
 * DAO de dbo.OrdenesServicio con sus detalles (dbo.DetalleOrdenServicios y
 * dbo.DetalleOrdenRepuestos). Sigue el mismo modelo de ClienteDAO.
 *
 * Insertar, actualizar y eliminar usan una transaccion para que la orden y
 * sus detalles se guarden completos o no se guarde nada.
 *
 * @author Daniel Gonzalez
 */
public class OrdenServicioDAO implements DAO<OrdenServicio, Integer> {

    private static final String SELECT_ORDENES
            = "SELECT O.Codigo, O.CedulaCliente, C.Nombre AS NombreCliente, "
            + "O.Placa, V.Marca, V.Modelo, "
            + "O.CedulaMecanico, M.Nombre AS NombreMecanico, M.Especialidad, "
            + "O.FechaRecepcion, O.Observaciones, O.Estado, O.Total "
            + "FROM dbo.OrdenesServicio O "
            + "INNER JOIN dbo.Clientes C ON O.CedulaCliente = C.Cedula "
            + "INNER JOIN dbo.Vehiculos V ON O.Placa = V.Placa "
            + "INNER JOIN dbo.Mecanicos M ON O.CedulaMecanico = M.Cedula ";

    @Override
    public ArrayList<OrdenServicio> listar() {

        ArrayList<OrdenServicio> ordenes = new ArrayList<OrdenServicio>();

        String sql = SELECT_ORDENES + "ORDER BY O.Codigo";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                ordenes.add(crearOrden(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar ordenes: " + ex.getMessage());
        }

        return ordenes;
    }

    /**
     * Busca la orden e incluye sus servicios y repuestos.
     */
    @Override
    public OrdenServicio buscar(Integer codigo) {

        String sql = SELECT_ORDENES + "WHERE O.Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    OrdenServicio orden = crearOrden(resultado);
                    double totalGuardado = orden.getTotal();

                    cargarDetalles(conexion, orden);

                    // Si la orden no tiene detalles se respeta el total guardado
                    if (orden.getServicios()[0] == null
                            && orden.getRepuestos()[0] == null) {
                        orden.setTotal(totalGuardado);
                    }
                    return orden;
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar orden: " + ex.getMessage());
        }

        return null;
    }

    public boolean existe(Integer codigo) {

        String sql = "SELECT COUNT(*) FROM dbo.OrdenesServicio WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getInt(1) > 0;
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al verificar orden: " + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean insertar(OrdenServicio orden) {

        String sql
                = "INSERT INTO dbo.OrdenesServicio "
                + "(Codigo, CedulaCliente, Placa, CedulaMecanico, "
                + "FechaRecepcion, Observaciones, Estado, Total) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            conexion.setAutoCommit(false);

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setInt(1, orden.getCodigo());
                asignarDatos(sentencia, orden, 2);
                sentencia.executeUpdate();

                insertarDetalles(conexion, orden);

                conexion.commit();
                return true;

            } catch (Exception ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (Exception ex) {
            System.out.println("Error al insertar orden: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Actualiza la orden y reemplaza sus detalles. El codigo de la orden no
     * se cambia porque los pagos y los detalles dependen de el.
     */
    @Override
    public boolean actualizar(Integer codigoOriginal, OrdenServicio orden) {

        String sql
                = "UPDATE dbo.OrdenesServicio "
                + "SET CedulaCliente = ?, "
                + "Placa = ?, "
                + "CedulaMecanico = ?, "
                + "FechaRecepcion = ?, "
                + "Observaciones = ?, "
                + "Estado = ?, "
                + "Total = ? "
                + "WHERE Codigo = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            conexion.setAutoCommit(false);

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                asignarDatos(sentencia, orden, 1);
                sentencia.setInt(8, codigoOriginal);

                if (sentencia.executeUpdate() == 0) {
                    conexion.rollback();
                    return false;
                }

                orden.setCodigo(codigoOriginal);
                borrarDetalles(conexion, codigoOriginal);
                insertarDetalles(conexion, orden);

                conexion.commit();
                return true;

            } catch (Exception ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (Exception ex) {
            System.out.println("Error al actualizar orden: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Elimina la orden y sus detalles. Si la orden tiene pagos registrados
     * la base de datos no permite borrarla y se devuelve false.
     */
    @Override
    public boolean eliminar(Integer codigo) {

        String sql = "DELETE FROM dbo.OrdenesServicio WHERE Codigo = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            conexion.setAutoCommit(false);

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                borrarDetalles(conexion, codigo);

                sentencia.setInt(1, codigo);
                boolean eliminado = sentencia.executeUpdate() > 0;

                conexion.commit();
                return eliminado;

            } catch (Exception ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (Exception ex) {
            System.out.println("Error al eliminar orden: " + ex.getMessage());
            return false;
        }
    }

    public int siguienteCodigo() {

        String sql = "SELECT ISNULL(MAX(Codigo), 400) + 1 FROM dbo.OrdenesServicio";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1);
            }

        } catch (Exception ex) {
            System.out.println("Error al obtener el codigo: " + ex.getMessage());
        }

        return -1;
    }

    /**
     * Asigna CedulaCliente..Total (7 columnas) empezando en la posicion
     * indicada.
     */
    private void asignarDatos(PreparedStatement sentencia, OrdenServicio orden,
            int inicio) throws Exception {

        sentencia.setString(inicio, orden.getCliente().getCedula());
        sentencia.setString(inicio + 1, orden.getVehiculo().getPlaca());
        sentencia.setString(inicio + 2, orden.getMecanico().getCedula());
        sentencia.setString(inicio + 3, orden.getFechaRecepcion());
        sentencia.setString(inicio + 4, orden.getObservaciones());
        sentencia.setString(inicio + 5, orden.getEstado());
        sentencia.setDouble(inicio + 6, orden.getTotal());
    }

    private void insertarDetalles(Connection conexion, OrdenServicio orden)
            throws Exception {

        String sqlServicio
                = "INSERT INTO dbo.DetalleOrdenServicios "
                + "(CodigoOrden, CodigoServicio) VALUES (?, ?)";

        String sqlRepuesto
                = "INSERT INTO dbo.DetalleOrdenRepuestos "
                + "(CodigoOrden, CodigoRepuesto, Cantidad, PrecioUnitario) "
                + "VALUES (?, ?, ?, ?)";

        // Un servicio solo puede ir una vez por orden (llave primaria)
        Map<Integer, Servicio> servicios = new LinkedHashMap<Integer, Servicio>();
        for (Servicio servicio : orden.getServicios()) {
            if (servicio != null) {
                servicios.put(servicio.getCodigo(), servicio);
            }
        }

        // Si un repuesto se agrego varias veces se guarda con su cantidad
        Map<Integer, Integer> cantidades = new LinkedHashMap<Integer, Integer>();
        Map<Integer, Repuesto> repuestos = new LinkedHashMap<Integer, Repuesto>();
        for (Repuesto repuesto : orden.getRepuestos()) {
            if (repuesto != null) {
                Integer codigo = repuesto.getCodigo();
                Integer actual = cantidades.get(codigo);
                cantidades.put(codigo, actual == null ? 1 : actual + 1);
                repuestos.put(codigo, repuesto);
            }
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(sqlServicio)) {
            for (Integer codigoServicio : servicios.keySet()) {
                sentencia.setInt(1, orden.getCodigo());
                sentencia.setInt(2, codigoServicio);
                sentencia.executeUpdate();
            }
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(sqlRepuesto)) {
            for (Integer codigoRepuesto : repuestos.keySet()) {
                sentencia.setInt(1, orden.getCodigo());
                sentencia.setInt(2, codigoRepuesto);
                sentencia.setInt(3, cantidades.get(codigoRepuesto));
                sentencia.setDouble(4, repuestos.get(codigoRepuesto).getPrecio());
                sentencia.executeUpdate();
            }
        }
    }

    private void borrarDetalles(Connection conexion, int codigoOrden)
            throws Exception {

        try (PreparedStatement sentencia = conexion.prepareStatement(
                "DELETE FROM dbo.DetalleOrdenServicios WHERE CodigoOrden = ?")) {
            sentencia.setInt(1, codigoOrden);
            sentencia.executeUpdate();
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(
                "DELETE FROM dbo.DetalleOrdenRepuestos WHERE CodigoOrden = ?")) {
            sentencia.setInt(1, codigoOrden);
            sentencia.executeUpdate();
        }
    }

    private void cargarDetalles(Connection conexion, OrdenServicio orden)
            throws Exception {

        String sqlServicios
                = "SELECT S.Codigo, S.Nombre, S.Descripcion, S.Precio, S.Fecha, "
                + "S.Completado, S.DuracionEstimada, S.Estado "
                + "FROM dbo.DetalleOrdenServicios D "
                + "INNER JOIN dbo.Servicios S ON D.CodigoServicio = S.Codigo "
                + "WHERE D.CodigoOrden = ?";

        String sqlRepuestos
                = "SELECT R.Codigo, R.Nombre, R.Descripcion, D.PrecioUnitario, "
                + "D.Cantidad, R.Estado "
                + "FROM dbo.DetalleOrdenRepuestos D "
                + "INNER JOIN dbo.Repuestos R ON D.CodigoRepuesto = R.Codigo "
                + "WHERE D.CodigoOrden = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sqlServicios)) {
            sentencia.setInt(1, orden.getCodigo());
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    orden.agregarServicio(new Servicio(
                            resultado.getInt("Codigo"),
                            resultado.getString("Descripcion"),
                            resultado.getDouble("Precio"),
                            resultado.getString("Fecha"),
                            resultado.getBoolean("Completado"),
                            orden.getVehiculo(),
                            orden.getMecanico(),
                            resultado.getString("Nombre"),
                            resultado.getInt("DuracionEstimada"),
                            resultado.getBoolean("Estado")
                    ));
                }
            }
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(sqlRepuestos)) {
            sentencia.setInt(1, orden.getCodigo());
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int cantidad = resultado.getInt("Cantidad");
                    // Una unidad por posicion, asi calcularTotal() suma bien
                    for (int i = 0; i < cantidad; i++) {
                        orden.agregarRepuesto(new Repuesto(
                                resultado.getInt("Codigo"),
                                resultado.getString("Nombre"),
                                resultado.getString("Descripcion"),
                                resultado.getDouble("PrecioUnitario"),
                                1,
                                resultado.getBoolean("Estado")
                        ));
                    }
                }
            }
        }
    }

    private OrdenServicio crearOrden(ResultSet resultado) throws Exception {

        Cliente cliente = new Cliente(
                resultado.getString("CedulaCliente"),
                resultado.getString("NombreCliente"),
                "", "", "", "", true
        );

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(resultado.getString("Placa"));
        vehiculo.setMarca(resultado.getString("Marca"));
        vehiculo.setModelo(resultado.getString("Modelo"));

        Mecanico mecanico = new Mecanico(
                resultado.getString("CedulaMecanico"),
                resultado.getString("NombreMecanico"),
                resultado.getString("Especialidad"),
                "", "", true
        );

        return new OrdenServicio(
                resultado.getInt("Codigo"),
                cliente,
                vehiculo,
                mecanico,
                resultado.getString("FechaRecepcion"),
                resultado.getString("Observaciones"),
                resultado.getString("Estado"),
                resultado.getDouble("Total")
        );
    }
}
