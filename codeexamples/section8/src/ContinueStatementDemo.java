public class ContinueStatementDemo {
    public static void main(String[] args) {
        for (int i=0; i<10; i++) {
            if(i%2==0){
                continue; //skip printing even numbers
            }
            System.out.println(i);
        }
    }
}
