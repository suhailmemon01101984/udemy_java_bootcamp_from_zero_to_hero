public class SwitchExpressionDemo {
    public static void main(String[] args) {
        String fruitName = "blabla";
        switch (fruitName){
            case "Banana", "Apple" -> System.out.println("$1.0 charged");// want to charge $1 for both banana and apple
//                break;//break not required in switch expression it is implicit
            case "Grapes" -> System.out.println("$2.0 charged");
            case "Pineapple" -> System.out.println("$2.5 charged");
            case "Mango" -> System.out.println("$3.0 charged");
            default -> System.out.println("Pick a valid fruit");
        }
        //you can use switch expression to return value as well to be stored inside a variable
        String output = switch (fruitName){
            case "Banana", "Apple" -> "$1.0 charged";// want to charge $1 for both banana and apple
            case "Grapes" -> "$2.0 charged";
            case "Pineapple" -> "$2.5 charged";
            case "Mango" -> "$3.0 charged";
            default -> "Pick a valid fruit";
        };
        System.out.println(output);
        String output1 = switch (fruitName){
            case "Banana", "Apple" -> {
                System.out.println("$1.0 charged");
                yield "$1.0"; //yield to be used to return when your case statement has multiple statements
            }
            case "Grapes" -> {
                System.out.println("$2.0 charged");
                yield "$2.0";
            }
            case "Pineapple" -> {
                System.out.println("$2.5 charged");
                yield "$2.5";
            }
            case "Mango" -> {
                System.out.println("$3.0 charged");
                yield "$3.0";
            }
            default -> {
                System.out.println("Pick a valid fruit");
                yield "xxxxx";
            }
        };
        System.out.println(output1);
    }
}
