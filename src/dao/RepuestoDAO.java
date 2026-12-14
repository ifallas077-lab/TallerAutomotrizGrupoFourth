package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Repuesto;

/**
 * DAO de la tabla dbo.Repuestos. Sigue el mismo modelo de ClienteDAO.
 *
 * @author Daniel Gonzalez
 */
public class RepuestoDAO implements DAO<Repuesto, Integer> {

    private static final String SELECT_REPUESTOS
            = "SELECT Codigo, Nombre, Descripcion, Precio, Cantidad, Estado "
            + "FROM dbo.Repuestos ";

    @Override
    public ArrayList<Repuesto> listar() {

        ArrayList<Repuesto> repuestos = new ArrayList<Repuesto>();

        String sql = SELECT_REPUESTOS + "ORDER BY Codigo";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                repuestos.add(crearRepuesto(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar repuestos: " + ex.getMessage());
        }

        return repuestos;
    }

    @Override
    public Repuesto buscar(Integer codigo) {

        String sql = SELECT_REPUESTOS + "WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearRepuesto(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar repuesto: " + ex.getMessage());
        }

        return null;
    }

    public boolean existe(Integer codigo) {

        String sql = "SELECT COUNT(*) FROM dbo.Repuestos WHERE Codigo = ?";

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
            System.out.println("Error al verificar repuesto: " + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean insertar(Repuesto repuesto) {

        String sql
                = "INSERT INTO dbo.Repuestos "
                + "(Codigo, Nombre, Descripcion, Precio, Cantidad, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, repuesto.getCodigo());
            sentencia.setString(2, repuesto.getNombre());
            sentencia.setString(3, repuesto.getDescripcion());
            sentencia.setDouble(4, repuesto.getPrecio());
            sentencia.setInt(5, repuesto.getCantidad());
            sentencia.setBoolean(6, repuesto.isEstado());

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar repuesto: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer codigoOriginal, Repuesto repuesto) {

        String sql
                = "UPDATE dbo.Repuestos "
                + "SET Codigo = ?, "
                + "Nombre = ?, "
                + "Descripcion = ?, "
                + "Precio = ?, "
                + "Cantidad = ?, "
                + "Estado = ? "
                + "WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, repuesto.getCodigo());
            sentencia.setString(2, repuesto.getNombre());
            sentencia.setString(3, repuesto.getDescripcion());
            sentencia.setDouble(4, repuesto.getPrecio());
            sentencia.setInt(5, repuesto.getCantidad());
            sentencia.setBoolean(6, repuesto.isEstado());
            sentencia.setInt(7, codigoOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar repuesto: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer codigo) {

        String sql = "DELETE FROM dbo.Repuestos WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar repuesto: " + ex.getMessage());
            return false;
        }
    }

    private Repuesto crearRepuesto(ResultSet resultado) throws Exception {

        return new Repuesto(
                resultado.getInt("Codigo"),
                resultado.getString("Nombre"),
                resultado.getString("Descripcion"),
                resultado.getDouble("Precio"),
                resultado.getInt("Cantidad"),
                resultado.getBoolean("Estado")
        );
    }
}
