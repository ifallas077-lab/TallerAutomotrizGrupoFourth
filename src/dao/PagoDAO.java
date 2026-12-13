/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import bd.ConexionBD;
import dao.DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.Pago;
import modelo.OrdenServicio;
import modelo.Usuario;
/**
 *
 * @author jorge
 */
public class PagoDAO implements DAO<Pago, Integer> {

    @Override
    public ArrayList<Pago> listar() {

        ArrayList<Pago> pagos = new ArrayList<Pago>();

        String sql = "SELECT p.*, u.NombreUsuario, u.Rol, u.Activo "
                + "FROM dbo.Pagos p "
                + "INNER JOIN dbo.Usuarios u ON p.IdUsuario = u.Id "
                + "ORDER BY p.Codigo";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()
        ) {

            while (resultado.next()) {

                pagos.add(crearPago(resultado));

            }

        } catch (SQLException ex) {

            System.out.println("Error al listar pagos: "
                    + ex.getMessage());
        }

        return pagos;
    }

    @Override
    public Pago buscar(Integer codigo) {

        String sql = "SELECT p.*, u.NombreUsuario, u.Rol, u.Activo "
                + "FROM dbo.Pagos p "
                + "INNER JOIN dbo.Usuarios u ON p.IdUsuario = u.Id "
                + "WHERE p.Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {

                    return crearPago(resultado);

                }
            }

        } catch (SQLException ex) {

            System.out.println("Error al buscar pago: "
                    + ex.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(Pago pago) {

        String sql = "INSERT INTO dbo.Pagos "
                + "(Codigo, CodigoOrden, Fecha, Monto, MetodoPago, IdUsuario) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(1, pago.getCodigo());
            sentencia.setInt(2, pago.getOrden().getCodigo());
            sentencia.setString(3, pago.getFecha());
            sentencia.setDouble(4, pago.getMonto());
            sentencia.setString(5, pago.getMetodoPago());
            sentencia.setInt(6, pago.getUsuarioRegistro().getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {

            System.out.println("Error al insertar pago: "
                    + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(Integer codigoOriginal, Pago pago) {

        String sql = "UPDATE dbo.Pagos SET "
                + "Codigo = ?, CodigoOrden = ?, Fecha = ?, "
                + "Monto = ?, MetodoPago = ?, IdUsuario = ? "
                + "WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(1, pago.getCodigo());
            sentencia.setInt(2, pago.getOrden().getCodigo());
            sentencia.setString(3, pago.getFecha());
            sentencia.setDouble(4, pago.getMonto());
            sentencia.setString(5, pago.getMetodoPago());
            sentencia.setInt(6, pago.getUsuarioRegistro().getId());
            sentencia.setInt(7, codigoOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {

            System.out.println("Error al actualizar pago: "
                    + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(Integer codigo) {

        String sql = "DELETE FROM dbo.Pagos WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(1, codigo);

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {

            System.out.println("Error al eliminar pago: "
                    + ex.getMessage());
        }

        return false;
    }

    private Pago crearPago(ResultSet resultado) throws SQLException {

        OrdenServicio orden = new OrdenServicio(
                resultado.getInt("CodigoOrden"),
                null,
                null,
                null,
                "",
                "",
                "",
                0
        );

        Usuario usuario = new Usuario(
                resultado.getInt("IdUsuario"),
                resultado.getString("NombreUsuario"),
                "",
                resultado.getString("Rol"),
                resultado.getBoolean("Activo")
        );

        Pago pago = new Pago(
                resultado.getInt("Codigo"),
                orden,
                resultado.getString("Fecha"),
                resultado.getDouble("Monto"),
                resultado.getString("MetodoPago"),
                usuario
        );

        return pago;
    }

    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> usuarios = new ArrayList<Usuario>();

        String sql = "SELECT Id, NombreUsuario, Rol, Activo "
                + "FROM dbo.Usuarios WHERE Activo = 1 "
                + "ORDER BY NombreUsuario";

        try (
                Connection conexion = ConexionBD.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()
        ) {

            while (resultado.next()) {

                Usuario usuario = new Usuario(
                        resultado.getInt("Id"),
                        resultado.getString("NombreUsuario"),
                        "",
                        resultado.getString("Rol"),
                        resultado.getBoolean("Activo")
                );

                usuarios.add(usuario);
            }

        } catch (SQLException ex) {

            System.out.println("Error al listar usuarios: "
                    + ex.getMessage());
        }

        return usuarios;
    }
}
