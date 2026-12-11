public class main {
    public static void main(String[] args){
        System.out.println("Hola desde MASTER!");
        int resultado;
        resultado = sumar(3, 5);
        System.out.println("La suma es: " + resultado);
    }

    static int sumar(int a, int b) {
        return a + b;
    }
}