package bd;

import dao.ClienteDAO;
import dao.DAO;
import java.util.ArrayList;
import java.util.Collections;
import modelo.Cliente;
import modelo.ComparadorClientePorNombre;
import modelo.Resumible;

public class PruebaDAO {

    public static void main(String[] args) {
        DAO<Cliente, String> clientes = new ClienteDAO();

        ArrayList<Cliente> lista = clientes.listar();
        System.out.println("Clientes: " + lista.size());

        Collections.sort(lista, new ComparadorClientePorNombre());

        ArrayList<Resumible> resumibles = new ArrayList<>(lista);
        for (Resumible r : resumibles) {
            r.mostrarInformacion();
            System.out.println("----------------------------------");
        }
    }
}
