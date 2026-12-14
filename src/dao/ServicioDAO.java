package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import modelo.Mecanico;
import modelo.Servicio;
import modelo.Vehiculo;

/**
 * DAO de la tabla dbo.Servicios. Sigue el mismo modelo de ClienteDAO.
 *
 * @author Daniel Gonzalez
 */
public class ServicioDAO implements DAO<Servicio, Integer> {

    private static final String SELECT_SERVICIOS
            = "SELECT S.Codigo, S.Nombre, S.Descripcion, S.Precio, S.Fecha, "
            + "S.Completado, S.Placa, V.Marca, V.Modelo, "
            + "S.CedulaMecanico, M.Nombre AS NombreMecanico, M.Especialidad, "
            + "S.DuracionEstimada, S.Estado "
            + "FROM dbo.Servicios S "
            + "LEFT JOIN dbo.Vehiculos V ON S.Placa = V.Placa "
            + "LEFT JOIN dbo.Mecanicos M ON S.CedulaMecanico = M.Cedula ";

    @Override
    public ArrayList<Servicio> listar() {

        ArrayList<Servicio> servicios = new ArrayList<Servicio>();

        String sql = SELECT_SERVICIOS + "ORDER BY S.Codigo";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                servicios.add(crearServicio(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar servicios: " + ex.getMessage());
        }

        return servicios;
    }

    @Override
    public Servicio buscar(Integer codigo) {

        String sql = SELECT_SERVICIOS + "WHERE S.Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearServicio(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar servicio: " + ex.getMessage());
        }

        return null;
    }

    public boolean existe(Integer codigo) {

        String sql = "SELECT COUNT(*) FROM dbo.Servicios WHERE Codigo = ?";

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
            System.out.println("Error al verificar servicio: " + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean insertar(Servicio servicio) {

        String sql
                = "INSERT INTO dbo.Servicios "
                + "(Codigo, Nombre, Descripcion, Precio, Fecha, Completado, "
                + "Placa, CedulaMecanico, DuracionEstimada, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, servicio.getCodigo());
            asignarDatos(sentencia, servicio, 2);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar servicio: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer codigoOriginal, Servicio servicio) {

        String sql
                = "UPDATE dbo.Servicios "
                + "SET Codigo = ?, "
                + "Nombre = ?, "
                + "Descripcion = ?, "
                + "Precio = ?, "
                + "Fecha = ?, "
                + "Completado = ?, "
                + "Placa = ?, "
                + "CedulaMecanico = ?, "
                + "DuracionEstimada = ?, "
                + "Estado = ? "
                + "WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, servicio.getCodigo());
            asignarDatos(sentencia, servicio, 2);
            sentencia.setInt(11, codigoOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar servicio: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer codigo) {

        String sql = "DELETE FROM dbo.Servicios WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar servicio: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Asigna Nombre..Estado (9 columnas) empezando en la posicion indicada.
     * Si el servicio no trae fecha se guarda la fecha de hoy, porque la
     * columna Fecha es NOT NULL.
     */
    private void asignarDatos(PreparedStatement sentencia, Servicio servicio,
            int inicio) throws Exception {

        String fecha = servicio.getFecha();
        if (fecha == null || fecha.trim().isEmpty()) {
            fecha = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        }

        sentencia.setString(inicio, servicio.getNombre());
        sentencia.setString(inicio + 1, servicio.getDescripcion());
        sentencia.setDouble(inicio + 2, servicio.getPrecio());
        sentencia.setString(inicio + 3, fecha);
        sentencia.setBoolean(inicio + 4, servicio.isCompletado());

        if (servicio.getVehiculo() != null) {
            sentencia.setString(inicio + 5, servicio.getVehiculo().getPlaca());
        } else {
            sentencia.setNull(inicio + 5, Types.VARCHAR);
        }

        if (servicio.getMecanico() != null) {
            sentencia.setString(inicio + 6, servicio.getMecanico().getCedula());
        } else {
            sentencia.setNull(inicio + 6, Types.VARCHAR);
        }

        sentencia.setInt(inicio + 7, servicio.getDuracionEstimada());
        sentencia.setBoolean(inicio + 8, servicio.isEstado());
    }

    private Servicio crearServicio(ResultSet resultado) throws Exception {

        Vehiculo vehiculo = null;
        String placa = resultado.getString("Placa");
        if (placa != null) {
            vehiculo = new Vehiculo();
            vehiculo.setPlaca(placa);
            vehiculo.setMarca(resultado.getString("Marca"));
            vehiculo.setModelo(resultado.getString("Modelo"));
        }

        Mecanico mecanico = null;
        String cedulaMecanico = resultado.getString("CedulaMecanico");
        if (cedulaMecanico != null) {
            mecanico = new Mecanico(
                    cedulaMecanico,
                    resultado.getString("NombreMecanico"),
                    resultado.getString("Especialidad"),
                    "", "", true
            );
        }

        return new Servicio(
                resultado.getInt("Codigo"),
                resultado.getString("Descripcion"),
                resultado.getDouble("Precio"),
                resultado.getString("Fecha"),
                resultado.getBoolean("Completado"),
                vehiculo,
                mecanico,
                resultado.getString("Nombre"),
                resultado.getInt("DuracionEstimada"),
                resultado.getBoolean("Estado")
        );
    }
}
