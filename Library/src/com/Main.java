package com;

import com.service.LibraryService;
import com.service.ReportService;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Library management system is used for books management and also record borrow and return the book and show the book details and borrow record history
 */
class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        ReportService report = new ReportService();
        System.out.println("----------Welcome to Library Management System----------");
        boolean run = true;
        Scanner sc = new Scanner(System.in);
        while (run) {
            System.out.println("Enter your choice :");
            System.out.println("1.Add book \n 2.Update book \n 3.Remove book \n 4.Borrow book \n 5.Return book \n 6.Show Report \n 7.Get book by id");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: {
                    System.out.println("Enter book title :");
                    String title = sc.nextLine();
                    System.out.println("Enter author name:");
                    String author = sc.nextLine();
                    System.out.println("Enter book category:");
                    String category = sc.nextLine();
                    library.addBook(title, author, category);
                    break;
                }
                case 2: {
                    System.out.println("Enter book id :");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter book title :");
                    String title = sc.nextLine();
                    System.out.println("Enter author name:");
                    String author = sc.nextLine();
                    System.out.println("Enter book category:");
                    String category = sc.nextLine();
                    library.updateBook(id, title, author, category);
                    break;
                }
                case 3: {
                    System.out.println("Enter book id :");
                    int id = sc.nextInt();
                    sc.nextLine();
                    library.deleteBook(id);
                    break;
                }
                case 4: {
                    System.out.println("Enter book id :");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter student name:");
                    String student = sc.nextLine();
                    library.borrowBook(id, student);
                    break;
                }
                case 5: {
                    System.out.println("Enter book id :");
                    int id = sc.nextInt();
                    sc.nextLine();
                    library.returnBook(id);
                    break;
                }
                case 6: {
                    System.out.println("Choose sub category: \n a.Available books \n b.Borrowed books \n c.Categories with books count \n d.Top 3 most borrowed books \n e.Students borrowed atLeast 2 books list \n f.Books borrowed between dates  ");
                    char option = sc.nextLine().charAt(0);
                    if (option == 'a') {
                        report.showAvailableBooks();
                    } else if (option == 'b') {
                        report.showBorrowedBooks();
                    } else if (option == 'c') {
                        report.showCategoryCounts();
                    } else if (option == 'd') {
                        report.showTop3Books();
                    } else if (option == 'e') {
                        report.studentsBorrowedAtLeast2Books();
                    } else if (option == 'f') {
                        boolean getDate = true;
                        while (getDate) {
                            try {
                                LocalDate start = null;
                                LocalDate end = null;
                                System.out.println("Enter From date (YYYY-MM-DD):");
                                start = LocalDate.parse(sc.nextLine());
                                System.out.println("Enter to Date (YYYY-MM-DD):");
                                end = LocalDate.parse(sc.nextLine());
                                report.borrowedBetweenDates(start, end);
                                getDate = false;
                            } catch (DateTimeException error) {
                                System.out.println("Invalid date.Enter valid date.");
                            }
                        }
                    } else {
                        System.out.println("Enter correct option between a to f");
                    }
                    break;
                }
                case 7: {
                    System.out.println("Enter book id :");
                    int id = sc.nextInt();
                    library.getBookById(id);
                    break;
                }
                default: {
                    System.out.println("Invalid choice. Enter correct choice between 1 to 7.");
                }
            }
        }
    }
}