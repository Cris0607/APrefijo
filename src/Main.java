public class Main {
    public static void main(String[] args) {
        APrefijo<String> arbol = new APrefijo<>();

        arbol.insertar("ana", "0991111111");
        arbol.insertar("ana", "ana@gmail.com");
        arbol.insertar("andres", "0992222222");
        arbol.insertar("carlos", "0993333333");

        System.out.println("¿Existe ana? " + arbol.contiene("ana"));
        System.out.println("¿Existe andres? " + arbol.contiene("andres"));
        System.out.println("¿Existe carla? " + arbol.contiene("carla"));

        System.out.println("Datos de ana: " + arbol.getDatos("ana"));
        System.out.println("Datos de andres: " + arbol.getDatos("andres"));
        System.out.println("Datos de carla: " + arbol.getDatos("carla"));
    }
}