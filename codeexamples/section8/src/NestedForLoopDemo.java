public class NestedForLoopDemo {
    public static void main(String[] args) {
        int number = 5;
        int result;
        for (int i = 1; i <=number; i++){
            for (int j = 1; j <= 10; j++){
                result = i * j;
                System.out.println(i + " * " + j + " = " + result);
            }
        }
        int rows = 7;
        for (int i = 1; i <= rows; i++){
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
