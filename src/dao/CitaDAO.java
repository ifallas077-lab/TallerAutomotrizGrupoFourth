/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import modelo.Citas;
import modelo.Cliente;
import modelo.Usuario;
import modelo.Vehiculo;

/**
 *
 * @author Isaac Fallas
 */
public class CitaDAO implements DAO<Citas, Integer> {

    private static final String SELECT_CITAS
            = "SELECT CI.Codigo, CI.Fecha, CI.Hora, CI.Motivo, CI.Estado, "
            + "CI.CedulaCliente, C.Nombre, CI.Placa, CI.IdUsuarioRegistro "
            + "FROM dbo.Citas CI "
            + "INNER JOIN dbo.Clientes C ON CI.CedulaCliente = C.Cedula ";

    @Override
    public ArrayList<Citas> listar() {

        ArrayList<Citas> citas = new ArrayList<Citas>();

        String sql = SELECT_CITAS + "ORDER BY CI.Fecha, CI.Hora";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql); ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                citas.add(crearCita(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar citas: " + ex.getMessage());
        }

        return citas;
    }

    @Override
    public Citas buscar(Integer codigo) {

        String sql = SELECT_CITAS + "WHERE CI.Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearCita(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar cita: " + ex.getMessage());
        }

        return null;
    }

    public ArrayList<Citas> buscarPorCliente(String cedula) {

        ArrayList<Citas> citas = new ArrayList<Citas>();

        String sql = SELECT_CITAS + "WHERE CI.CedulaCliente = ? ORDER BY CI.Fecha, CI.Hora";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cedula);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    citas.add(crearCita(resultado));
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar citas del cliente: " + ex.getMessage());
        }

        return citas;
    }

    public int siguienteCodigo() {

        String sql = "SELECT ISNULL(MAX(Codigo), 300) + 1 FROM dbo.Citas";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql); ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1);
            }

        } catch (Exception ex) {
            System.out.println("Error al obtener el codigo: " + ex.getMessage());
        }

        return -1;
    }

    @Override
    public boolean insertar(Citas cita) {

        String sql
                = "INSERT INTO dbo.Citas "
                + "(Codigo, Fecha, Hora, Motivo, Estado, CedulaCliente, Placa, IdUsuarioRegistro) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, cita.getCodigo());
            sentencia.setString(2, cita.getFecha());
            sentencia.setString(3, cita.getHora());
            sentencia.setString(4, cita.getMotivo());
            sentencia.setString(5, cita.getEstado());
            sentencia.setString(6, cita.getCliente().getCedula());
            sentencia.setString(7, cita.getVehiculo().getPlaca());
            asignarUsuario(sentencia, 8, cita);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar cita: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer codigoOriginal, Citas cita) {

        String sql
                = "UPDATE dbo.Citas "
                + "SET Fecha = ?, "
                + "Hora = ?, "
                + "Motivo = ?, "
                + "Estado = ?, "
                + "CedulaCliente = ?, "
                + "Placa = ?, "
                + "IdUsuarioRegistro = ? "
                + "WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cita.getFecha());
            sentencia.setString(2, cita.getHora());
            sentencia.setString(3, cita.getMotivo());
            sentencia.setString(4, cita.getEstado());
            sentencia.setString(5, cita.getCliente().getCedula());
            sentencia.setString(6, cita.getVehiculo().getPlaca());
            asignarUsuario(sentencia, 7, cita);
            sentencia.setInt(8, codigoOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar cita: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer codigo) {

        String sql = "DELETE FROM dbo.Citas WHERE Codigo = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, codigo);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar cita: " + ex.getMessage());
            return false;
        }
    }

    private void asignarUsuario(PreparedStatement sentencia, int posicion,
            Citas cita) throws Exception {

        if (cita.getUsuarioRegistro() != null) {
            sentencia.setInt(posicion, cita.getUsuarioRegistro().getId());
        } else {
            sentencia.setNull(posicion, Types.INTEGER);
        }
    }

    private Citas crearCita(ResultSet resultado) throws Exception {

        Cliente cliente = new Cliente(
                resultado.getString("CedulaCliente"),
                resultado.getString("Nombre"),
                "", "", "", "", true
        );

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(resultado.getString("Placa"));

        Usuario usuario = null;
        int idUsuario = resultado.getInt("IdUsuarioRegistro");
        if (!resultado.wasNull()) {
            usuario = new Usuario(idUsuario, "", "", "", true);
        }

        return new Citas(
                resultado.getInt("Codigo"),
                resultado.getString("Fecha"),
                resultado.getString("Hora"),
                resultado.getString("Motivo"),
                resultado.getString("Estado"),
                cliente,
                vehiculo,
                usuario
        );
    }
}
