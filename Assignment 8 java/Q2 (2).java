public class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    // Constructor using super()
    public AdministrativeEmployee(int employeeId, String name, double basicSalary, String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    // Getters and Setters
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

    // Override calculateSalary() to add 50 EGP per working hour
    @Override
    public double calculateSalary() {
        return super.calculateSalary() + (workingHours * 50.0);
    }

    // Override displayInfo()
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    // Override toString()
    @Override
    public String toString() {
        return "AdministrativeEmployee [ID=" + getEmployeeId() + ", Name=" + getName() + 
               ", Basic Salary=" + getBasicSalary() + " EGP, Department=" + department + 
               ", Working Hours=" + workingHours + "]";
    }
}