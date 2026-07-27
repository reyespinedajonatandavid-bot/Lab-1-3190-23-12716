import java.util.Stack;

public class HolaMundo {
    public static void main(String[] args) {

        System.out.println("Hola Mundo");

        Stack<String> pila = new Stack<>();

        pila.push("Libro");
        pila.push("Cuaderno");
        pila.push("Lápiz");

        System.out.println("\nElementos de la pila:");
        while (!pila.isEmpty()) {
            System.out.println(pila.pop());
        }
    }
}
