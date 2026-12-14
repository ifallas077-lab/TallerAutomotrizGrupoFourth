package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Mecanico;

/**
 * DAO de la tabla dbo.Mecanicos. Sigue el mismo modelo de ClienteDAO.
 *
 * @author Daniel Sanchez
 */
public class MecanicoDAO implements DAO<Mecanico, String> {

    private static final String SELECT_MECANICOS
            = "SELECT Cedula, Nombre, Especialidad, Telefono, Correo, Estado "
            + "FROM dbo.Mecanicos ";

    @Override
    public ArrayList<Mecanico> listar() {

        ArrayList<Mecanico> mecanicos = new ArrayList<Mecanico>();

        String sql = SELECT_MECANICOS + "ORDER BY Nombre";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                mecanicos.add(crearMecanico(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar mecanicos: " + ex.getMessage());
        }

        return mecanicos;
    }

    @Override
    public Mecanico buscar(String cedula) {

        String sql = SELECT_MECANICOS + "WHERE Cedula = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cedula);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearMecanico(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar mecanico: " + ex.getMessage());
        }

        return null;
    }

    public boolean existe(String cedula) {

        String sql = "SELECT COUNT(*) FROM dbo.Mecanicos WHERE Cedula = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cedula);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getInt(1) > 0;
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al verificar mecanico: " + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean insertar(Mecanico mecanico) {

        String sql
                = "INSERT INTO dbo.Mecanicos "
                + "(Cedula, Nombre, Especialidad, Telefono, Correo, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, mecanico.getCedula());
            sentencia.setString(2, mecanico.getNombre());
            sentencia.setString(3, mecanico.getEspecialidad());
            sentencia.setString(4, mecanico.getTelefono());
            sentencia.setString(5, mecanico.getCorreo());
            sentencia.setBoolean(6, mecanico.isEstado());

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar mecanico: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(String cedulaOriginal, Mecanico mecanico) {

        String sql
                = "UPDATE dbo.Mecanicos "
                + "SET Cedula = ?, "
                + "Nombre = ?, "
                + "Especialidad = ?, "
                + "Telefono = ?, "
                + "Correo = ?, "
                + "Estado = ? "
                + "WHERE Cedula = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, mecanico.getCedula());
            sentencia.setString(2, mecanico.getNombre());
            sentencia.setString(3, mecanico.getEspecialidad());
            sentencia.setString(4, mecanico.getTelefono());
            sentencia.setString(5, mecanico.getCorreo());
            sentencia.setBoolean(6, mecanico.isEstado());
            sentencia.setString(7, cedulaOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar mecanico: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String cedula) {

        String sql = "DELETE FROM dbo.Mecanicos WHERE Cedula = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cedula);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar mecanico: " + ex.getMessage());
            return false;
        }
    }

    private Mecanico crearMecanico(ResultSet resultado) throws Exception {

        return new Mecanico(
                resultado.getString("Cedula"),
                resultado.getString("Nombre"),
                resultado.getString("Especialidad"),
                resultado.getString("Telefono"),
                resultado.getString("Correo"),
                resultado.getBoolean("Estado")
        );
    }
}
