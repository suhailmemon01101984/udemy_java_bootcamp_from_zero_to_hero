public class LocalVariablesDemo {
    public static void main(String[] args) {
        //System.out.println(x);x cannot be accessed from this main method because x is local variable to the other method
        int x = 0; //successful because this variable scope is different from the other x in mymethod.

    }
    public void myMethod(){
        //System.out.println(x);error because x is not declared yet
        int x = 10;
        System.out.println(x); //if you need to access x of main then you have to first create object of the class and then access it's x
    }
}
