package studentinformationsystem;
public class StudentInformationSystem {
    public static void main(String[] args) {
        String studentName = "Nur Kyra Miza Binti Mohd Nahar";
        String studentID = "S85017";

        int mark1 = 85;
        int mark2 = 90;

        System.out.println("===== STUDENT INFORMATION SYSTEM =====");

        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);

        System.out.println("First Mark: " + mark1);
        System.out.println("Second Mark: " + mark2);
        int totalMark = mark1 + mark2;

System.out.println("Total Mark: " + totalMark);

if (totalMark >= 160) {
    System.out.println("Result: Excellent");
} else if (totalMark >= 120) {
    System.out.println("Result: Good");
} else {
    System.out.println("Result: Needs Improvement");
}
    }
    
}
