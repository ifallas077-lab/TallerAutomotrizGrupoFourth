package dao;

import java.util.ArrayList;

public interface DAO<T, K> {

    ArrayList<T> listar();

    T buscar(K clave);

    boolean insertar(T objeto);

    boolean actualizar(K claveOriginal, T objeto);

    boolean eliminar(K clave);
}
