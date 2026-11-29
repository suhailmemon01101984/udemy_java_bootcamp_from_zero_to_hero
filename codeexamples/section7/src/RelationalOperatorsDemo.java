public class RelationalOperatorsDemo {
    public static void main(String[] args) {
        int num1 = 9;
        int num2 = 9;
        int num3 = 9;
        boolean isSame = num1 == num2;
        boolean a = true;
        boolean b = false;
        boolean isEqual = a == b;
        //boolean isSimilar = num1 == num2 == num3; //fails because java first does num1 == num2 which results in boolean output and you cant equat boolean output with num3 which is an int. that is not allowed.
        boolean isSimilar = (num1 == num2) && (num2 == num3); // this works
        int num4 = 5;
        int num5 = 10;
        boolean isNotEqual = num4 != num5;
        int num8 = 9;
        int num9 = 6;
        double num10 = Double.NaN;
        boolean isGreaterThanOrEqual;
        isGreaterThanOrEqual = num8 >= num9;//true
        isGreaterThanOrEqual = num10 >= Double.NaN;//false
        //isGreaterThanOrEqual = true >= false; //compilation error you can't use this operator for boolean datatypes
        //isGreaterThanOrEqual = "Hello" >= "World"; //same compilation error
    }
}
