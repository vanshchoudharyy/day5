package day5;

public class Studentup {

    private int studentId;
    private String name;
    private double gpa;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Invalid GPA");
            return;
        }
        this.gpa = gpa;
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.setStudentId(101);
        s.setName("Vansh");

        s.setGpa(3.5);
        System.out.println(s.getGpa());

        s.setGpa(5.0);
        System.out.println(s.getGpa());
    }
}
