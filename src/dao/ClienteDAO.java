package dao;

import bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Cliente;

public class ClienteDAO implements DAO<Cliente, String> {

    @Override
    public ArrayList<Cliente> listar() {

        ArrayList<Cliente> clientes
                = new ArrayList<Cliente>();

        String sql
                = "SELECT Cedula, Nombre, Telefono, Correo, "
                + "Direccion, FechaRegistro, Estado "
                + "FROM dbo.Clientes "
                + "ORDER BY Nombre";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql);

                ResultSet resultado
                        = sentencia.executeQuery()
        ) {

            while (resultado.next()) {

                clientes.add(
                        crearCliente(resultado)
                );
            }

        } catch (Exception ex) {

            System.out.println(
                    "Error al listar clientes: "
                    + ex.getMessage()
            );
        }

        return clientes;
    }

    @Override
    public Cliente buscar(
            String cedula
    ) {

        String sql
                = "SELECT Cedula, Nombre, Telefono, Correo, "
                + "Direccion, FechaRegistro, Estado "
                + "FROM dbo.Clientes "
                + "WHERE Cedula = ?";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    cedula
            );

            try (
                    ResultSet resultado
                            = sentencia.executeQuery()
            ) {

                if (resultado.next()) {

                    return crearCliente(resultado);
                }
            }

        } catch (Exception ex) {

            System.out.println(
                    "Error al buscar cliente: "
                    + ex.getMessage()
            );
        }

        return null;
    }

    public boolean existe(
            String cedula
    ) {

        String sql
                = "SELECT COUNT(*) "
                + "FROM dbo.Clientes "
                + "WHERE Cedula = ?";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    cedula
            );

            try (
                    ResultSet resultado
                            = sentencia.executeQuery()
            ) {

                if (resultado.next()) {

                    return resultado.getInt(1) > 0;
                }
            }

        } catch (Exception ex) {

            System.out.println(
                    "Error al verificar cliente: "
                    + ex.getMessage()
            );
        }

        return false;
    }

    @Override
    public boolean insertar(
            Cliente cliente
    ) {

        String sql
                = "INSERT INTO dbo.Clientes "
                + "(Cedula, Nombre, Telefono, Correo, "
                + "Direccion, FechaRegistro, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    cliente.getCedula()
            );

            sentencia.setString(
                    2,
                    cliente.getNombre()
            );

            sentencia.setString(
                    3,
                    cliente.getTelefono()
            );

            sentencia.setString(
                    4,
                    cliente.getCorreo()
            );

            sentencia.setString(
                    5,
                    cliente.getDireccion()
            );

            sentencia.setString(
                    6,
                    cliente.getFechaRegistro()
            );

            sentencia.setBoolean(
                    7,
                    cliente.isEstado()
            );

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {

            System.out.println(
                    "Error al insertar cliente: "
                    + ex.getMessage()
            );

            return false;
        }
    }

    @Override
    public boolean actualizar(
            String cedulaOriginal,
            Cliente cliente
    ) {

        String sql
                = "UPDATE dbo.Clientes "
                + "SET Cedula = ?, "
                + "Nombre = ?, "
                + "Telefono = ?, "
                + "Correo = ?, "
                + "Direccion = ?, "
                + "FechaRegistro = ?, "
                + "Estado = ? "
                + "WHERE Cedula = ?";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    cliente.getCedula()
            );

            sentencia.setString(
                    2,
                    cliente.getNombre()
            );

            sentencia.setString(
                    3,
                    cliente.getTelefono()
            );

            sentencia.setString(
                    4,
                    cliente.getCorreo()
            );

            sentencia.setString(
                    5,
                    cliente.getDireccion()
            );

            sentencia.setString(
                    6,
                    cliente.getFechaRegistro()
            );

            sentencia.setBoolean(
                    7,
                    cliente.isEstado()
            );

            sentencia.setString(
                    8,
                    cedulaOriginal
            );

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {

            System.out.println(
                    "Error al actualizar cliente: "
                    + ex.getMessage()
            );

            return false;
        }
    }

    @Override
    public boolean eliminar(
            String cedula
    ) {

        String sql
                = "DELETE FROM dbo.Clientes "
                + "WHERE Cedula = ?";

        try (
                Connection conexion
                        = ConexionBD.conectar();

                PreparedStatement sentencia
                        = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    cedula
            );

            return sentencia.executeUpdate() > 0;

        } catch (Exception ex) {

            System.out.println(
                    "Error al eliminar cliente: "
                    + ex.getMessage()
            );

            return false;
        }
    }

    private Cliente crearCliente(
            ResultSet resultado
    ) throws Exception {

        return new Cliente(
                resultado.getString(
                        "Cedula"
                ),
                resultado.getString(
                        "Nombre"
                ),
                resultado.getString(
                        "Telefono"
                ),
                resultado.getString(
                        "Correo"
                ),
                resultado.getString(
                        "Direccion"
                ),
                resultado.getString(
                        "FechaRegistro"
                ),
                resultado.getBoolean(
                        "Estado"
                )
        );
    }
}
