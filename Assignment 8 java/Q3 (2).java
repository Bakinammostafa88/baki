
class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }

    public void displayInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary + " EGP");
    }

    @Override
    public String toString() {
        return "Employee [ID=" + employeeId + ", Name=" + name + ", Basic Salary=" + basicSalary + " EGP]";
    }
}

class Lecturer extends Employee {
    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary, String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getNumberOfCourses() {
        return numberOfCourses;
    }

    public void setNumberOfCourses(int numberOfCourses) {
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (numberOfCourses * 1000.0);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Number of Courses: " + numberOfCourses);
    }

    @Override
    public String toString() {
        return "Lecturer [ID=" + getEmployeeId() + ", Name=" + getName() + 
               ", Basic Salary=" + getBasicSalary() + " EGP, Specialization=" + specialization + 
               ", Courses=" + numberOfCourses + "]";
    }
}

class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary, String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (workingHours * 50.0);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return "AdministrativeEmployee [ID=" + getEmployeeId() + ", Name=" + getName() + 
               ", Basic Salary=" + getBasicSalary() + " EGP, Department=" + department + 
               ", Working Hours=" + workingHours + "]";
    }
}