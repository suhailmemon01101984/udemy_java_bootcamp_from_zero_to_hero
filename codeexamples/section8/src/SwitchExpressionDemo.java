public class SwitchExpressionDemo {
    public static void main(String[] args) {
        String fruitName = "Apple";
        switch (fruitName){
            case "Banana", "Apple" -> System.out.println("$1.0 charged");// want to charge $1 for both banana and apple
//                break;//break not required in switch expression it is implicity
            case "Grapes" -> System.out.println("$2.0 charged");
            case "Pineapple" -> System.out.println("$2.5 charged");
            case "Mango" -> System.out.println("$3.0 charged");
            default -> System.out.println("Pick a valid fruit");
        }
    }
}
