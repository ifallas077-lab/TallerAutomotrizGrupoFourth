/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Usuario;

/**
 *
 * @author Isaac Fallas
 */
public class UsuarioDAO implements DAO<Usuario, Integer> {

    @Override
    public ArrayList<Usuario> listar() {

        ArrayList<Usuario> usuarios = new ArrayList<Usuario>();

        String sql
                = "SELECT Id, NombreUsuario, Contrasena, Rol, Activo "
                + "FROM dbo.Usuarios "
                + "ORDER BY Id";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql); ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                usuarios.add(crearUsuario(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar usuarios: " + ex.getMessage());
        }

        return usuarios;
    }

    @Override
    public Usuario buscar(Integer id) {

        String sql
                = "SELECT Id, NombreUsuario, Contrasena, Rol, Activo "
                + "FROM dbo.Usuarios "
                + "WHERE Id = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearUsuario(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar usuario: " + ex.getMessage());
        }

        return null;
    }

    public Usuario iniciarSesion(String nombreUsuario, String contrasena) {

        String sql
                = "SELECT Id, NombreUsuario, Contrasena, Rol, Activo "
                + "FROM dbo.Usuarios "
                + "WHERE NombreUsuario = ? AND Contrasena = ? AND Activo = 1";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, nombreUsuario);
            sentencia.setString(2, contrasena);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearUsuario(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al iniciar sesion: " + ex.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(Usuario usuario) {

        String sql
                = "INSERT INTO dbo.Usuarios "
                + "(Id, NombreUsuario, Contrasena, Rol, Activo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, usuario.getId());
            sentencia.setString(2, usuario.getNombreUsuario());
            sentencia.setString(3, usuario.getContrasena());
            sentencia.setString(4, usuario.getRol());
            sentencia.setBoolean(5, usuario.isActivo());

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar usuario: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer idOriginal, Usuario usuario) {

        String sql
                = "UPDATE dbo.Usuarios "
                + "SET NombreUsuario = ?, "
                + "Contrasena = ?, "
                + "Rol = ?, "
                + "Activo = ? "
                + "WHERE Id = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, usuario.getNombreUsuario());
            sentencia.setString(2, usuario.getContrasena());
            sentencia.setString(3, usuario.getRol());
            sentencia.setBoolean(4, usuario.isActivo());
            sentencia.setInt(5, idOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar usuario: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer id) {

        String sql = "DELETE FROM dbo.Usuarios WHERE Id = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar usuario: " + ex.getMessage());
            return false;
        }
    }

    private Usuario crearUsuario(ResultSet resultado) throws Exception {

        return new Usuario(
                resultado.getInt("Id"),
                resultado.getString("NombreUsuario"),
                resultado.getString("Contrasena"),
                resultado.getString("Rol"),
                resultado.getBoolean("Activo")
        );
    }
}
