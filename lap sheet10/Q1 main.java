public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Ahmed");
        Student s2 = new Student(102, "Mona");
        Student s3 = new Student(103, "Ali");
        Student s4 = new Student(104, "Sara");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total Students: " +
                Student.getStudentCount());
    }
}