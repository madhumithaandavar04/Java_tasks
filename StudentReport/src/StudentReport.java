import java.util.*;

class Student {
    static int counter = 0;
    private int id;
    private String name;
    private int totalMarks;
    private int obtainedMarks;
    private char grade;
    ArrayList<Integer> markList = new ArrayList<>();

    public Student(String name, ArrayList<Integer> marks, int totalMarks) {
        this.id = ++counter;
        this.name = name;
        this.totalMarks = totalMarks;
        this.markList = marks;
        calculateObtainedMarks(marks);
        this.grade = calculateGrade();

    }

    /**
     * calculate total marks
     *
     * @param marks
     */
    public void calculateObtainedMarks(ArrayList<Integer> marks) {
        int total = 0;
        for (Integer mark : marks) {
            total += mark;
        }
        this.obtainedMarks = total;
    }

    public int getId() {
        return this.id;
    }

    /**
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * return grade
     * @return
     */
    public char getGrade() {
        return this.grade;
    }

    /**
     *
     * @return total marks
     */
    public int getTotalMarks() {
        return this.totalMarks;
    }

    /**
     *
     * @return obtained marks
     */
    public int getObtainedMarks() {
        return this.obtainedMarks;
    }

    /**
     *
     * @return grade
     */
    public char calculateGrade() {
        int percentage = (totalMarks / obtainedMarks) * 100;
        return (percentage >= 90) ? 'A' : (percentage >= 80) ? 'B' : (percentage >= 70) ? 'C' : (percentage >= 60) ? 'D' : (percentage >= 50) ? 'E' : 'F';
    }

    /**
     *
     * @return details
     */
    public String toString() {
        return "Name : " + this.name + "\n" + "Id : " + this.id + "\n" + "Marks : " + this.obtainedMarks + " / " + this.totalMarks + "\n" + "Grade : " + this.grade;
    }
}

public class StudentReport {
    static HashMap<Integer, Student> studentDetails = new HashMap<>();

    /**
     * print report
     * @param id
     */
    public void printReport(int id) {
        if (studentDetails.containsKey(id)) {
            Student student = studentDetails.get(id);
            System.out.println(
                    "--------Student Report----------" + "\n" + "student name:" + student.getName() + "Marks:"
                            + student.getTotalMarks() + "/" + student.getObtainedMarks() + "\n" + "Grade:" + student.getGrade());
        } else {
            System.out.println("Invalid id. Kindly enter correct id");
        }
    }

    /**
     * create student
     * @param name
     * @param marks
     * @param totalMarks
     */
    public void createStudent(String name, ArrayList<Integer> marks, int totalMarks) {
        Student student = new Student(name, marks, totalMarks);
        studentDetails.put(student.getId(), student);
        System.out.println("Student creates Successfully . Student id is " + student.getId());
    }

    /**
     * get student by id
     * @param id
     */
    public void getStudentById(int id) {
        Student student = studentDetails.get(id);
        System.out.println("-----------STUDENT DETAILS----------");
        System.out.println(student);
    }
    /**
     * get all students
     */
    public void getAllStudents() {
        System.out.println("---------All Students details----------");
        for (Map.Entry<Integer, Student> entry : studentDetails.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentReport studentReport = new StudentReport();
        boolean iswork = true;
        while (iswork) {
            System.out.println("---Welcome to Student management system-----" + '\n' + "Enter your choice:" + '\n'
                    + "1.Create Student" + '\n' + "2.Show My details" + "\n" + "3.Show all students details" + "\n" + "4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.println("Enter your details:");
                System.out.println("Enter name:");
                String name = sc.nextLine();
                if (name.isEmpty()) {
                    System.out.println("Error : name is missing");
                    return;
                }
                System.out.println("Enter total no of subjects");
                int subjects = sc.nextInt();
                ArrayList<Integer> marks = new ArrayList<>();
                System.out.println("Enter each subject totalMark");
                int totalMarkForPerSubject = sc.nextInt();
                for (int i = 0; i < subjects; i++) {
                    System.out.println("Enter mark for subject" + (i + 1));
                    int subjectMark = sc.nextInt();
                    if (subjectMark <= totalMarkForPerSubject && subjectMark >= 0) {
                        marks.add(subjectMark);
                    } else {
                        System.out.println("Enter valid mark");
                        return;
                    }
                }
                studentReport.createStudent(name, marks, totalMarkForPerSubject * subjects);
            } else if (choice == 2) {
                System.out.println("Enter your student id to print the Report:");
                int id = sc.nextInt();
                studentReport.getStudentById(id);
            } else if (choice == 3) {
                studentReport.getAllStudents();
            } else if (choice == 4) {
                System.out.println("---------Thank you----------");
                iswork = false;
            } else {
                System.out.println("Invalid choice. Enter between 1 and 4");
            }
        }
        sc.close();
    }
}
