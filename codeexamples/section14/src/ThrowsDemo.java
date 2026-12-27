import com.eazybytes.exception.Division;

//the other dev notices the 2 exceptions in division.java and handles for them using custom logic as shown below in try/catch.
public class ThrowsDemo {
    public static void main(String[] args) {
        Division division = new Division();
        try {
            System.out.println(division.divide("4", "0"));
        } catch (NumberFormatException | ArithmeticException ex) {
            System.out.println("invalid data provided. please provide valid data. should not be alphanumeric and 2nd number should not be 0");
        }
    }
}
