public class SerieFibo {
    public static void main(String[] args) {
        int n = 10; // Número de términos de la serie de Fibonacci
        int a = 0, b = 1;
        System.out.print("Serie de Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int temp = a;
            a = b;
            b = temp + b;
        }
    }
}
