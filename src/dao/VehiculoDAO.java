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
import modelo.Cliente;
import modelo.Vehiculo;

/**
 *
 * @author Isaac Fallas
 */
public class VehiculoDAO implements DAO<Vehiculo, String> {

    @Override
    public ArrayList<Vehiculo> listar() {
        ArrayList<Vehiculo> vehiculos = new ArrayList<Vehiculo>();

        String sql
                = "SELECT V.Placa, V.Marca, V.Modelo, V.Anio, V.Kilometraje, "
                + "V.Tipo, V.Estado, V.CedulaPropietario, C.Nombre "
                + "FROM dbo.Vehiculos V "
                + "LEFT JOIN dbo.Clientes C ON V.CedulaPropietario = C.Cedula "
                + "ORDER BY V.Placa";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql); ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                vehiculos.add(crearVehiculo(resultado));
            }

        } catch (Exception ex) {
            System.out.println("Error al listar vehiculos: " + ex.getMessage());
        }

        return vehiculos;
    }

    @Override
    public Vehiculo buscar(String placa) {

        String sql
                = "SELECT V.Placa, V.Marca, V.Modelo, V.Anio, V.Kilometraje, "
                + "V.Tipo, V.Estado, V.CedulaPropietario, C.Nombre "
                + "FROM dbo.Vehiculos V "
                + "LEFT JOIN dbo.Clientes C ON V.CedulaPropietario = C.Cedula "
                + "WHERE V.Placa = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, placa);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return crearVehiculo(resultado);
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al buscar vehiculo: " + ex.getMessage());
        }

        return null;
    }

    public boolean existe(String placa) {

        String sql = "SELECT COUNT(*) FROM dbo.Vehiculos WHERE Placa = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, placa);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getInt(1) > 0;
                }
            }

        } catch (Exception ex) {
            System.out.println("Error al verificar vehiculo: " + ex.getMessage());
        }

        return false;
    }

    @Override
    public boolean insertar(Vehiculo vehiculo) {

        String sql
                = "INSERT INTO dbo.Vehiculos "
                + "(Placa, Marca, Modelo, Anio, Kilometraje, Tipo, Estado, CedulaPropietario) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, vehiculo.getPlaca());
            sentencia.setString(2, vehiculo.getMarca());
            sentencia.setString(3, vehiculo.getModelo());
            sentencia.setInt(4, vehiculo.getAnio());
            sentencia.setDouble(5, vehiculo.getKilometraje());
            sentencia.setString(6, vehiculo.getTipo());
            sentencia.setBoolean(7, vehiculo.isEstado());
            asignarPropietario(sentencia, 8, vehiculo);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al insertar vehiculo: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(String placaOriginal, Vehiculo vehiculo) {

        String sql
                = "UPDATE dbo.Vehiculos "
                + "SET Placa = ?, "
                + "Marca = ?, "
                + "Modelo = ?, "
                + "Anio = ?, "
                + "Kilometraje = ?, "
                + "Tipo = ?, "
                + "Estado = ?, "
                + "CedulaPropietario = ? "
                + "WHERE Placa = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, vehiculo.getPlaca());
            sentencia.setString(2, vehiculo.getMarca());
            sentencia.setString(3, vehiculo.getModelo());
            sentencia.setInt(4, vehiculo.getAnio());
            sentencia.setDouble(5, vehiculo.getKilometraje());
            sentencia.setString(6, vehiculo.getTipo());
            sentencia.setBoolean(7, vehiculo.isEstado());
            asignarPropietario(sentencia, 8, vehiculo);
            sentencia.setString(9, placaOriginal);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar vehiculo: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String placa) {

        String sql = "DELETE FROM dbo.Vehiculos WHERE Placa = ?";

        try (
                Connection conexion = ConexionBD.conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, placa);

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar vehiculo: " + ex.getMessage());
            return false;
        }
    }

    private void asignarPropietario(PreparedStatement sentencia, int posicion,
            Vehiculo vehiculo) throws Exception {

        if (vehiculo.getPropietario() != null) {
            sentencia.setString(posicion, vehiculo.getPropietario().getCedula());
        } else {
            sentencia.setNull(posicion, Types.VARCHAR);
        }
    }

    private Vehiculo crearVehiculo(ResultSet resultado) throws Exception {

        Vehiculo vehiculo = new Vehiculo(
                resultado.getString("Placa"),
                resultado.getString("Marca"),
                resultado.getString("Modelo"),
                resultado.getInt("Anio"),
                resultado.getDouble("Kilometraje"),
                resultado.getString("Tipo"),
                resultado.getBoolean("Estado")
        );

        String cedula = resultado.getString("CedulaPropietario");

        if (cedula != null) {
            Cliente propietario = new Cliente(
                    cedula,
                    resultado.getString("Nombre"),
                    "", "", "", "", true
            );
            vehiculo.setPropietario(propietario);
        }

        return vehiculo;
    }
}
