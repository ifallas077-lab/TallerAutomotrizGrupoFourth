package bd;

import dao.ClienteDAO;
import modelo.Cliente;

public class PruebaDAO {

    public static void main(String[] args) {
        ClienteDAO clientes = new ClienteDAO();
        System.out.println("Clientes: " + clientes.listar().size());
        for (Cliente cliente : clientes.listar()) {
            cliente.mostrarInformacion();
            System.out.println("----------------------------------");
        }
    }
}
