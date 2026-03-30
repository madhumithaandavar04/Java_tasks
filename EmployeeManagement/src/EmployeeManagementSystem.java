import java.util.HashMap;
import java.util.Scanner;

class Employee {
    static int counter = 0;
    private int id;
    private String name;
    private int salary;
    private int years;
    public Employee(String name, int salary, int years) {
        this.setName(name);
        this.setSalary(salary);
        this.setYears(years);
        this.id = ++counter;
    }
    /**
     * get the id of the employee
     * @return id
     */
    public int getId() {
        return this.id;
    }

    /**
     *get the name of the employee
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     *get the salary of the employee
     * @return salary
     */
    public double getSalary() {
        return this.salary;
    }

    /**
     *get the years of the employee
     * @return years
     */
    public int getYears() {
        return this.years;
    }
    /**
     * set the name of the employee
     * @param name
     */
    public void setName(String name) throws IllegalArgumentException {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Invalid name!");

        } else {
            this.name = name;
        }
    }
    /**
     * set the salary of the employee
     * @param salary
     */
    public void setSalary(int salary) throws IllegalArgumentException {
        if (salary < 1000) {
            throw new IllegalArgumentException("Salary is too low");

        } else {
            this.salary = salary;
        }
    }
    /**
     * set the years of the employee
     * @param years
     */
    public void setYears(int years) throws IllegalArgumentException {
        if (years < 0) {
            throw new IllegalArgumentException("Years cannot be negative");
        } else {
            this.years = years;
        }
    }
    /**
     * display the slip of the employee
     */
    public void paySlip() {
        double bonus = this.salary * 0.05 * this.years; // 5 percent bonus per year
        double tax = (this.salary + bonus) * 0.10; // 10 percent tax
        double net = (this.salary + bonus) - tax;
        System.out.println("----Payslip------");
        System.out.printf("Name:%s\n", this.name);
        System.out.printf("Bonus:%.2f\n", bonus);
        System.out.printf("Tax: $ %.2f\n", tax);
        System.out.printf("Net Salary: $ %.2f\n", net);
    }
}
public class EmployeeManagementSystem {
    static HashMap<Integer, Employee> employees = new HashMap<>();
    public void createEmployee(String name, int salary, int years) {
        try {
            Employee newEmployee = new Employee(name, salary, years);
            employees.put(newEmployee.getId(), newEmployee);

            System.out.println("Employee has successfully created.Your employee id is" + newEmployee.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error:" + e.getMessage());
        }
    }
    /**
     * calculate bonus and tax and net amount
     */
    public void payslip(int id) {
        if (employees.containsKey(id)) {
            Employee employee = employees.get(id);
            employee.paySlip();
        } else {
            System.out.println("Please enter the correct employee id to see your slip.");
        }
    }
    public static void main(String[] args) {
        EmployeeManagementSystem employeeManagementSystem = new EmployeeManagementSystem();
        Scanner sc = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("---Welcome to Employee management system-----" + '\n' + "Enter your choice:" + '\n'
                    + "1.Create Employee" + '\n' + "2.Show My PaySlip" + "\n" + "3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.println("Enter the employee details:");
                System.out.println("Enter name:");
                String name = sc.nextLine();
                System.out.println("Enter Salary");
                int salary = sc.nextInt();
                System.out.println("Enter years:");
                int years = sc.nextInt();
                employeeManagementSystem.createEmployee(name, salary, years);
            } else if (choice == 2) {
                System.out.println("Enter your employeeId to see your payslip:");
                int employeeId = sc.nextInt();
                employeeManagementSystem.payslip(employeeId);
            } else if (choice == 3) {
                System.out.println("-----------Thank you -------------");
                run = false;
            } else {
                System.out.println("Invalid choice.Kindly enter between 1 and 3");
            }
        }
        sc.close();
    }
}
