class Student {

    private int studentId;
    private String studentName;

    private static int studentCount = 0;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount++;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}