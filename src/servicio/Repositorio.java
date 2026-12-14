package servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Repositorio<T> {
    private final List<T> elementos = new ArrayList<>();

    public void agregar(T elemento) {
        if (elemento != null) {
            elementos.add(elemento);
        }
    }

    public List<T> obtenerTodos() {
        return Collections.unmodifiableList(elementos);
    }

    public T obtenerPorIndice(int indice) {
        if (indice >= 0 && indice < elementos.size()) {
            return elementos.get(indice);
        }
        return null;
    }

    public int cantidad() {
        return elementos.size();
    }
}