package modelo;

import java.util.Comparator;

public class ComparadorClientePorNombre implements Comparator<Cliente> {

    @Override
    public int compare(Cliente c1, Cliente c2) {
        return c1.getNombre().compareToIgnoreCase(c2.getNombre());
    }
}
