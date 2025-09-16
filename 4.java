class Employee {
    private String empId, empName, department, empType;
    private double baseSalary;
    private static int totalEmployees = 0;
    private static int counter = 1;

    public Employee(String name, String dept, double salary) {
        this.empId = "E" + String.format("%03d", counter++);
        this.empName = name;
        this.department = dept;
        this.baseSalary = salary;
        this.empType = "Full-Time";
        totalEmployees++;
    }

    public Employee(String name, String dept, double rate, int hours) {
        this.empId = "E" + String.format("%03d", counter++);
        this.empName = name;
        this.department = dept;
        this.baseSalary = rate * hours;
        this.empType = "Part-Time";
        totalEmployees++;
    }

    public Employee(String name, String dept, double amount, boolean contract) {
        this.empId = "E" + String.format("%03d", counter++);
        this.empName = name;
        this.department = dept;
        this.baseSalary = amount;
        this.empType = "Contract";
        totalEmployees++;
    }

    public double calculateSalary() { return baseSalary; }
    public double calculateTax() {
        return switch (empType) {
            case "Full-Time" -> baseSalary * 0.2;
            case "Part-Time" -> baseSalary * 0.1;
            case "Contract" -> baseSalary * 0.05;
            default -> 0;
        };
    }

    public void generatePaySlip() {
        System.out.println(empId + " " + empName + " " + empType + " Salary:" + calculateSalary() + " Tax:" + calculateTax());
    }

    public static int getTotalEmployees() { return totalEmployees; }

    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", "IT", 5000);
        Employee e2 = new Employee("Bob", "HR", 20, 100);
        Employee e3 = new Employee("Charlie", "Finance", 4000, true);
        e1.generatePaySlip(); e2.generatePaySlip(); e3.generatePaySlip();
        System.out.println("Total Employees: " + Employee.getTotalEmployees());
    }
}
