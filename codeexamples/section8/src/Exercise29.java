public class Exercise29 {
    public static void main(String[] args) {
        System.out.println(calculateFactorial(4));
    }
    public static long calculateFactorial(int n) {
        long factorial = 1;
        int number = 1;

        // Write your logic below using do while
        do {
            factorial = factorial * number;
            number++;
        }while (number <= n);
        return factorial;
    }

}
