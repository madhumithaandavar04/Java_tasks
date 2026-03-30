package Employees;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Employee {
    private String name;
    private double salary;
    private int years;
    static HashMap<Integer, Employee> employees = new HashMap<>();
    static List<Integer> empId = new ArrayList<>();

    /**
     * set the name of the employee
     * 
     * @param n
     */
    public void setName(String n) {
        if (n.isEmpty()) {
            System.out.println("Invalid name!");

        } else {
            this.name = n;
        }
    }

    /**
     * set the salary of the employee
     * 
     * @param s
     */
    public void setSalary(double s) {
        if (s < 1000) {
            System.out.println("Salary is too low");

        } else {
            this.salary = s;
        }
    }

    /**
     * set the years of the employee
     * 
     * @param years
     */
    public void setYears(int years) {
        if (years < 0) {
            System.out.println("Years cannot be negative");
        } else {
            this.years = years;
        }
    }

    public void createEmployee(String name, int salary, int years) {
        this.setName(name);
        this.setSalary(salary);
        this.setYears(years);
        employees.put(empId.size() + 1, this);
        empId.add(empId.size() + 1);
        System.out.println("Employee has successfully created.Your employee id is" + empId);

    }

    /**
     * calculate bonus and tax and net amount
     */
    public void payslip(int empid) {
        if (empId.contains(empid)) {
            Employee emp = employees.get(empid);
            double bonus = emp.salary * 0.05 * emp.years; // 5 percent bonus per year
            double tax = (emp.salary + bonus) * 0.10; // 10 percent tax
            double net = (emp.salary + bonus) - tax;

            System.out.println("----Payslip------");
            System.out.println("Name" + emp.name);
            System.out.println("Bonus:" + bonus);
            System.out.println("Tax: $" + tax);
            System.out.println("Net Salary: $" + net);
        } else {
            System.out.println("Please enter the correct employee id to see your slip.");
        }

    }

}

public class Employees {
    public static void main(String[] args) {
        Employee emp = new Employee();
        Scanner sc = new Scanner(System.in);
        System.out.println("---Welcome to Employee management system-----" + '\n' + "Enter your choice:" + '\n'
                + "1.Create Employee" + '\n' + "2.Show My PaySlip" + "\n" + "3.Exit");
        int choice = sc.nextInt();
        sc.nextLine();
        while (choice != 3) {

            if (choice == 1) {
                System.out.println("Enter the employee details:");

                System.out.println("Enter name:");
                String name = sc.nextLine();
                System.out.println("Enter Salary");
                int salary = sc.nextInt();

                System.out.println("Enter years:");
                int years = sc.nextInt();
                emp.createEmployee(name, salary, years);
            } else if (choice == 2) {
                System.out.println("Enter your empId to see your payslip:");
                int empid = sc.nextInt();
                emp.payslip(empid);
            } else {
                System.out.println("Invalid choice.Kindly enter 1 or 2");
            }
            System.out.println("---Welcome to Employee management system-----" + '\n' + "Enter your choice:" + '\n'
                    + "1.Create Employee" + '\n' + "2.Show My PaySlip" + "\n" + "3.Exit");
            choice = sc.nextInt();

        }
        sc.close();
    }
}
