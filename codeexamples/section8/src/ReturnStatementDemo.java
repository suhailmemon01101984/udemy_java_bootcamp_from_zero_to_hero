public class ReturnStatementDemo {
    public static void main(String[] args) {
        System.out.println(getStudentGrade(90));
    }
    public static String getStudentGrade(int marks){
        if(marks>=40){
            return "Passed";
        }else {
            return "Failed";
        }
    }
}
