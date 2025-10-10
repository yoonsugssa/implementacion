public class funciones {
    public static int funciones(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        int valor1 = 50;
        int valor2 = 35;
        int resultado = funciones(valor1, valor2);

        System.out.println("La suma de " + valor1 + " y " + valor2 + " es: " + resultado);
    }
}