
import java.util.Scanner;

class Employee {

    private String name;
    private String empId;
    private double basicSalary;

    Employee(String name, String empId, double basicSalary) {
        this.name = name;
        this.empId = empId;
        this.basicSalary = basicSalary;
    }

    public String getName() {
        return name;
    }

    public String getEmpId() {
        return empId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + empId);
    }
}

class Developer extends Employee {

    private double technicalAllowance;

    Developer(String name, String empId, double basicSalary,
              double technicalAllowance) {

        super(name, empId, basicSalary);
        this.technicalAllowance = technicalAllowance;
    }

    public double calculateSalary() {
        return getBasicSalary() + technicalAllowance;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " + technicalAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class JavaDeveloper extends Developer {

    private String skillLevel;
    private double javaBonus;

    JavaDeveloper(String name, String empId, double basicSalary,
                  double technicalAllowance, String skillLevel,
                  double javaBonus) {

        super(name, empId, basicSalary, technicalAllowance);
        this.skillLevel = skillLevel;
        this.javaBonus = javaBonus;
    }

    public double calculateSalary() {
        return super.calculateSalary() + javaBonus;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " +
                           (calculateSalary() - getBasicSalary() - javaBonus));
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + javaBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class PythonDeveloper extends Developer {

    private double pythonBonus;

    PythonDeveloper(String name, String empId, double basicSalary,
                    double technicalAllowance, double pythonBonus) {

        super(name, empId, basicSalary, technicalAllowance);
        this.pythonBonus = pythonBonus;
    }

    public double calculateSalary() {
        return super.calculateSalary() + pythonBonus;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Python Developer");
        System.out.println("Python Bonus: " + pythonBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Manager extends Employee {

    private double managementAllowance;

    Manager(String name, String empId, double basicSalary,
            double managementAllowance) {

        super(name, empId, basicSalary);
        this.managementAllowance = managementAllowance;
    }

    public double calculateSalary() {
        return getBasicSalary() + managementAllowance;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Management Allowance: " +
                           managementAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();

        String name = sc.nextLine();
        String id = sc.nextLine();
        double salary = sc.nextDouble();

        Employee emp = null;

        if (salary < 10000 || salary > 500000) {
            System.out.println("Invalid Basic Salary");
            return;
        }

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            double allowance = sc.nextDouble();
            String skill = sc.next();
            double bonus = sc.nextDouble();

            emp = new JavaDeveloper(name, id, salary,
                                    allowance, skill, bonus);

        } else if (role.equalsIgnoreCase("PythonDeveloper")) {

            double allowance = sc.nextDouble();
            double bonus = sc.nextDouble();

            emp = new PythonDeveloper(name, id, salary,
                                      allowance, bonus);

        } else if (role.equalsIgnoreCase("Developer")) {

            double allowance = sc.nextDouble();

            emp = new Developer(name, id, salary, allowance);

        } else if (role.equalsIgnoreCase("Manager")) {

            double allowance = sc.nextDouble();

            emp = new Manager(name, id, salary, allowance);

        } else {
            System.out.println("Invalid Role");
            return;
        }

        emp.displayDetails();

        sc.close();
    }
}
