public class Exercise26 {
    public static void main(String[] args) {
        System.out.println(rankCalculator(90));
    }
    public static String rankCalculator(int score)
    {
        // Write your code below
        return score >= 90 ? "Grandmaster"
                : score >= 80 ? "Master"
                : score >= 70 ? "Expert"
                : score >= 60 ? "Intermediate"
                : "Beginner";
    }
}
