public class Student {
    private String name;
    private String studentId;
    private double grade;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
        this.grade = 0.0;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String toString() {
        return "Student[name=" + name + ", studentId=" + studentId + ", grade=" + grade + "]";
    }
}