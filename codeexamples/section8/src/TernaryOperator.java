public class TernaryOperator {
    public static void main(String[] args) {
        int x =10;
        int y;
//        if(x > 5){
//            y = 20;
//        }else {
//            y = 30;
//        }
        y = x > 5 ? 20 : 30; //using ternary operator approach and implement the same if/else statement
        System.out.println(y);
        sum(x, x > 5 ? 20 : 30);//use ternary operator to pass argument as well. you cannot do this with if/else
    }
    public static void sum(int x, int y) {
        System.out.println(x + y);
    }
}
