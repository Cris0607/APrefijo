public class Main {
    public static void main(String[] args) {
        APrefijo<String> arbol = new APrefijo<>();

        arbol.insertar("ana", "0991111111");
        arbol.insertar("ana", "ana@gmail.com");
        arbol.insertar("andres", "0992222222");
        arbol.insertar("carlos", "0993333333");

        System.out.println("Buscar ana: " + arbol.buscar("ana"));
        System.out.println("Buscar andres: " + arbol.buscar("andres"));
        System.out.println("Buscar carla: " + arbol.buscar("carla"));
    }
}