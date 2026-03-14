import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class APrefijo<E> {

    private Map<Character, APrefijo<E>> hijos;
    private boolean finNombre;
    private LinkedList<E> datos;

    //Constructor: crea un APrefijo vacío
    public APrefijo() {
        hijos = new HashMap<>();
        finNombre = false;
        datos = new LinkedList<>();
    }

    //Inserta una palabra completa con su dato asociado
    public void insertar(String palabra, E dato) {
        APrefijo<E> actual = this;

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);

            //Si no existe un hijo para ese carácter, se crea
            if (!actual.hijos.containsKey(c)) {
                actual.hijos.put(c, new APrefijo<E>());
            }

            //Avanza al siguiente nodo
            actual = actual.hijos.get(c);
        }

        //Al terminar la palabra, marcamos que aquí termina una palabra válida
        actual.finNombre = true;

        //Guardamos el dato asociado a esa palabra
        actual.datos.add(dato);
    }

    //Buscar el nodo final de una palabra
    private APrefijo<E> buscarNodo(String palabra) {
        APrefijo<E> actual = this;

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);

            if (!actual.hijos.containsKey(c)) {
                return null;
            }

            actual = actual.hijos.get(c);
        }

        return actual;
    }

    //Verifica si una palabra existe completa
    public boolean contiene(String palabra) {
        APrefijo<E> nodo = buscarNodo(palabra);
        return nodo != null && nodo.finNombre;
    }

    //Devuelve los datos asociados a la palabra
    public LinkedList<E> getDatos(String palabra) {
        APrefijo<E> nodo = buscarNodo(palabra);

        if (nodo != null && nodo.finNombre) {
            return nodo.datos;
        }

        return new LinkedList<>();
    }

    public LinkedList<E> buscar(String palabra) {
        APrefijo<E> actual = this;

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);

            if (!actual.hijos.containsKey(c)) {
                return new LinkedList<>(); // la palabra no existe
            }

            actual = actual.hijos.get(c);
        }

        if (actual.finNombre) {
            return actual.datos; // retorna todo lo asociado
        }

        return new LinkedList<>(); // existe el camino, pero no la palabra completa
    }
}