package com.model;
import java.time.LocalDate;

/**
 * Borrow record contain the borrow history of the book
 */
public class BorrowRecord {
    private int bookId;
    private String student;
    private LocalDate date;
    private String action;

    public BorrowRecord(int id,String student,LocalDate date,String action){
        this.bookId=id;
        this.student=student;
        this.date=date;
        this.action=action;
    }

    /**
     * get the action like borrow or return
     * @return action
     */
    public String getAction(){
        return this.action;
    }

    /**
     *get the bookId
     * @return book
     */
    public  int getBookId(){
        return this.bookId;
    }

    /**
     *get the student name
     * @return name
     */
  public String getStudent(){
        return this.student;
  }

    /**
     *get the borrow date
     * @return date
     */
  public LocalDate getDate(){
        return this.date;
  }
}
