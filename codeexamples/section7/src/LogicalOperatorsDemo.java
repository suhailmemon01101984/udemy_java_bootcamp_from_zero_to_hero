public class LogicalOperatorsDemo {
    public static void main(String[] args) {
        boolean isValid;
        isValid = !true;
        int num1 = 9;
        int num2 = 6;
        isValid = !(num1 > num2); //num1 is > num2 which means true so !true means false. hence isvalid becomes false
    }
}
