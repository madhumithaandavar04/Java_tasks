package com.model;

import java.time.LocalDate;

/**
 * Book class contain details of the book
 */
public class Book {
        static int counter=0;
        private int id;
        private String title;
        private String author;
        private String category;
        private boolean isBorrowed;
        private String borrowedBy;
        LocalDate borrowedOn;
    public Book(String title,String author,String category){
            this.id= ++Book.counter;
            this.title=title;
            this.author=author;
            this.category=category;
            this.isBorrowed=false;
            this.borrowedBy=null;
            this.borrowedOn=null;
    }
    /**
     * get the borrowed date
     * @return date
     */
    public LocalDate getBorrowedOn(){
            return this.borrowedOn;
    }

    /**
     *get the id of the book
     * @return id
     */
    public int getId(){
            return this.id;
    }

    /**
     *get the borrowed student name
     * @param student
     */
  public void setBorrowedBy(String student){
        this.borrowedBy=student;
  }

    /**
     *get the status of borrow
     * @return status
     */
    public boolean isBorrowed(){
        return this.isBorrowed;
    }

    /**
     *set the borrow status of the book
     * @param borrowed
     */
    public void setIsBorrowed(boolean borrowed){
        this.isBorrowed=borrowed;
    }

    /**
     * set the category of the book
     * @param category
     */
    public void setCategory(String category){
        this.category=category;
    }

    /**
     *set the author name
     * @param author
     */
    public void setAuthor(String author){
        this.author=author;
    }

    /**
     *set the title of the book
     * @param title
     */
    public void setTitle(String title){
        this.title=title;
    }

    /**
     *get the category of the book
     * @return book
     */
    public String getCategory(){
        return this.category;
    }

    /**
     * get the title of the book
     * @return title
     */
    public String getTitle(){
        return this.title;
    }


    /**
     *get the student name who borrows the book
     * @return name
     */
    public String getBorrowedBy(){
        return this.borrowedBy;
    }

    /**
     * get the author of the book
     * @return author
     */
    public String getAuthor(){
        return this.author;
    }
    /**
     *set the borrowed date
     * @param date
     */
    public void setBorrowedOn(LocalDate date){
        this.borrowedOn=date;
    }

    @Override
    public String toString(){
        return "Book id : "+getId()+"\n Book title : "+getTitle()+"\n Book Author : "+getAuthor()+"\n Book category : "+getCategory();
    }

}
