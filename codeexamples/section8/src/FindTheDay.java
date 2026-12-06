public class FindTheDay {
    public static void main(String[] args) {
        String whatIsToday = "Monday";
        if(whatIsToday.equals("Monday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Tuesday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Wednesday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Thursday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Friday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Saturday")) {
            System.out.println("weekend");
        }else if (whatIsToday.equals("Sunday")) {
            System.out.println("weekend");
        }else {
            System.out.println("invalid input");
        }

        if(whatIsToday.equals("Monday") || whatIsToday.equals("Tuesday") || whatIsToday.equals("Wednesday") || whatIsToday.equals("Thursday") || whatIsToday.equals("Friday")) {
            System.out.println("weekday");
        }else if (whatIsToday.equals("Saturday") || whatIsToday.equals("Sunday")) {
            System.out.println("weekend");
        } else {
            System.out.println("invalid input");
        }
    }
}
