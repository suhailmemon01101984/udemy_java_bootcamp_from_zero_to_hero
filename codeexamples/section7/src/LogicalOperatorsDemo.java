public class LogicalOperatorsDemo {
    public static void main(String[] args) {
        boolean isValid;
        isValid = !true;
        int num1 = 9;
        int num2 = 6;
        isValid = !(num1 > num2); //num1 is > num2 which means true so !true means false. hence isvalid becomes false
        boolean a = (num1 > 5) && ((num2 = 16) > 15); // true using short circuit AND
        boolean b = (num1 > 10) & ((num2 = 16) > 15); // false
        boolean c = (num1 < 10) || ((num2 = 18) > 15); // true using short circuit OR
        boolean d = (num1 > 5) ^ (num2 > 10);
    }
}
