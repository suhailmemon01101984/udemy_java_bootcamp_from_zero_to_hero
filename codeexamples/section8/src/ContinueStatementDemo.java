public class ContinueStatementDemo {
    public static void main(String[] args) {
        for (int i=0; i<10; i++) {
            if(i%2==0){
                continue; //skip printing even numbers
            }
            System.out.println(i);
        }

        outerForLoop:
        for(int i=1; i<5; i++){
            innerForLoop:
            for(int j=1; j<5; j++){
                if(j==2){
                    continue outerForLoop; //this will stop the innerloop and go on to the next iteration of outerloop
                }
                System.out.println("i="+i+" j="+j);
            }
        }
    }
}
