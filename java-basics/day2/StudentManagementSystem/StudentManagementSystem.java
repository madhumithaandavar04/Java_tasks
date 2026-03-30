package StudentManagementSystem;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.HashMap;

class Student {
    String name;
    private int totalMarks;
    private int obtainedMarks;
    private char grade;
    ArrayList<Integer> marks=new ArrayList<>();
    static HashMap<Integer, Student> studentDetails = new HashMap<>();

   
    public Student(String name, ArrayList<Integer> marks,int totalMarks) {
        this.name = name;
        this.totalMarks=totalMarks;
        this.marks.add(marks);
        calculateObtainedMarks(marks);
        this.grade=calculateGrade();
        
    }



    /**
     * calculate total marks
     * 
     * @param arr
     */
    public void calculateObtainedMarks(ArrayList<Integer> marks) {
        int total = 0;
        for (int i = 0; i < marks.size(); i++) {
            total += marks.get(0);
        }
        this.obtainedMarks = total;
      
    }

    /**
     * 
     * @return name
     */
    public String getName() {
        return name;
    }

    public char getGrade(){
        return this.grade;
    }

    
/**
 * 
 * @return
 */

    public int getTotalMarks(){
        return this.totalMarks;
    }
/**
 * 
 * @return
 */
    public int getObtainedMarks(){
        return this.obtainedMarks;
    }
    /**
     * 
     * @return grade
     */
    public char calculateGrade() {
        int percentage=(totalMarks/obtainedMarks)*100;
        if (percentage >= 90) {
            return 'A';

        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';

        } else if (percentage >= 50) {
            return 'E';

        }
        else {
            return 'F';
        }

    }

    public void printReport(int id) {
        if (studentDetails.containsKey(id)) {
            Student student = studentDetails.get(id);

            System.out.println(
                    "--------Student Report----------" + "\n" + "student name:" + student.getName() + "Marks:"
                            + student.getTotalMarks()+"/"+student.getObtainedMarks() + "\n" + "Grade:" + student.getGrade());
        } else {
            System.out.println("Invalid id. Kindly enter correct id");
        }
    }

}

public class StudentManagementSystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        System.out.println("---Welcome to Student management system-----" + '\n' + "Enter your choice:" + '\n'
                    + "1.Create Student" + '\n' + "2.Show Student Details by Id"+"\n"+"3.Show Student Details" + "\n" + "4.Exit");
        int choice = sc.nextInt();
        sc.nextLine();
        while (choice != 3) {

            if (choice == 1) {
                System.out.println("Enter your details:");
                System.out.println("Enter name:");
                String name = sc.nextLine();
                System.out.println("Enter your English Mark:");
                double eng = sc.nextDouble();
                System.out.println("Enter your Tamil Mark:");
                double tam = sc.nextDouble();
                System.out.println("Enter your Maths Mark:");
                double mat = sc.nextDouble();
                System.out.println("Enter your Science Mark:");
                double sci = sc.nextDouble();
                System.out.println("Enter your Social Mark:");
                double soc = sc.nextDouble();

                student.createStudent(name, eng, tam, mat, sci, soc);
            } else if (choice == 2) {
                System.out.println("Enter your student id to print the Report:");
                int sid = sc.nextInt();
                student.printReport(sid);
            }
            System.out.println("---Welcome to Student management system-----" + '\n' + "Enter your choice:" + '\n'
                    + "1.Create Student" + '\n' + "2.Show My details" + "\n" + "3.Exit");
            choice = sc.nextInt();
        }

        sc.close();

    }

}
