
public class Student {

    private String studName;
    private int studRollNumber;
    private double studMarks;

    public Student(String studName, int studRollNumber, double studMarks) {
        this.studName = studName;
        this.studRollNumber = studRollNumber;
        this.studMarks = studMarks;
    }

    public String getStudName() {
        return studName;
    }

    public int getStudRollNumber() {
        return studRollNumber;
    }

    public double getStudMarks() {
        return studMarks;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public void setStudRollNumber(int studRollNumber) {
        this.studRollNumber = studRollNumber;
    }

    public void setStudMarks(double studMarks) {
        this.studMarks = studMarks;
    }

    public String getStatus() {
        if (studMarks >= 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public void displayInformation() {
        System.out.println("Student Name: " + studName);
        System.out.println("Roll Number: " + studRollNumber);
        System.out.println("Student Marks: " + studMarks);
        System.out.println("Status: " + getStatus());
        System.out.println("--------------------------");
    }
}
