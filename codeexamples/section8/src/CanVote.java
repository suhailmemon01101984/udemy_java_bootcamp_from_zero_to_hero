public class CanVote {
    public static void main(String[] args) {
        boolean isCitizen = true;
        int age = 19;
        if((isCitizen == true) && (age > 18)) {
            System.out.println("you can vote");
        }else {
            System.out.println("you cannot vote");
        }
    }
}
