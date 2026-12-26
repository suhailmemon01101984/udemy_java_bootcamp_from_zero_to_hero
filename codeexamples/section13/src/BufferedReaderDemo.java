import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderDemo {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);
        System.out.println("please enter value");
        //int num = bf.read(); //num will store ascii rep of input.
        String input = bf.readLine();//input will store actual value
        System.out.println(input); //prints value inside input
    }
}
