public class NestedForLoopDemo {
    public static void main(String[] args) {
        int number = 10;
        int result;
        for (int i = 1; i <=number; i++){
            for (int j = 1; j <= number; j++){
                result = i * j;
                System.out.println(i + " * " + j + " = " + result);
            }
        }
    }
}
