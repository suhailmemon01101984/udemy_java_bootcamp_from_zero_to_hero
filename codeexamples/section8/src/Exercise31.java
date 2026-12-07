public class Exercise31 {
    public static void main(String[] args) {
        System.out.println(findDivisibleNumber(3,6));
    }

    public static int findDivisibleNumber(int num1, int num2) {
        if (num1 == 0 || num2 == 0) {
            throw new IllegalArgumentException("Numbers must not be zero");
        }

        int number = 1;
        while (true) {
            if (number % num1 == 0 && number % num2 == 0) {
                break;
            }
            number++;
        }
        return number;
    }

}