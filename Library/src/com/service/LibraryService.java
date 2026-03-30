package com.service;
import com.exception.LibraryException;
import com.model.ActionType;
import com.model.BorrowRecord;
import com.repository.DataStore;
import com.model.Book;
import com.validation.Validator;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * LibraryService give services to perform operations on books
 */
public class LibraryService {
    /**
     * adding book
     * @param title
     * @param author
     * @param category
     */
      public void addBook(String title,String author,String category){
         try {
             Validator.validateBookDetails(title,author,category);
             Book newBook = new Book(title, author, category);
            DataStore.booksById.put(newBook.getId(), newBook);
            DataStore.bookIdsByCategory.computeIfAbsent(category, k -> new LinkedHashSet<>()).add(newBook.getId());
             System.out.println("Book added with Id:" + newBook.getId());
         }
         catch(LibraryException e){
             System.out.println(e.getMessage());
         }
      }
    /**
     *get borrow by id
     * @param id
     * @return
     */
      public Book getBookById(int id){
          Book book=DataStore.booksById.get(id);
         try{
             Validator.validateId(id);
             DataStore.recentlyViewed.remove(Integer.valueOf(id));
             DataStore.recentlyViewed.addFirst(id);
              if(DataStore.recentlyViewed.size()>5){
                  DataStore.recentlyViewed.removeLast();
              }
          }catch (LibraryException e){
             System.out.println(e.getMessage());
         }
          return book;
      }
    /**
     * get book by category
     * @param category
     * @return booksList
     */
      public List<Book> getBooksByCategory(String category){
          Set<Integer> ids=DataStore.bookIdsByCategory.get(category);
          if(ids==null||ids.isEmpty()){
              return Collections.emptyList();
          }
          return ids.stream().map(DataStore.booksById::get).collect(Collectors.toList());
      }
    /**
     *update the book
     * @param id
     * @param title
     * @param author
     * @param category
     */
      public void updateBook(int id,String title,String author,String category){
          try {
              Validator.validForBorrowing(id);
              Book book = DataStore.booksById.get(id);
              if(!title.isEmpty()) {
                  book.setTitle(title);
              }
              if(!author.isEmpty()) {
                  book.setAuthor(author);
              }
              if(!category.isEmpty()) {
                  book.setCategory(category);
              }
              DataStore.booksById.put(book.getId(), book);
              System.out.println("Book updated successfully");
          } catch(LibraryException e){
              System.out.println(e.getMessage());
          }
      }
    /**
     * delete the book
     * @param id
     */
public void deleteBook(int id){
    try {
        Validator.validForBorrowing(id);
        Book book =DataStore.booksById.get(id);
        //remove book from primary store
       DataStore.booksById.remove(id);
        //remove if recently viewed
        DataStore.recentlyViewed.remove(Integer.valueOf(id));
        //remove from category store
        Set<Integer> categoryBooks = DataStore.bookIdsByCategory.get(book.getCategory());
        if (categoryBooks != null) {
            categoryBooks.remove(id);
        }
        if (DataStore.bookIdsByCategory.get(book.getCategory()).isEmpty()) {
            DataStore.bookIdsByCategory.remove(book.getCategory());
        }
        System.out.println("Book" + book.getTitle() + "removed successfully");
    } catch(LibraryException e){
        System.out.println(e.getMessage());
    }
}
     /**
     * Borrowing book
     * @param id
     * @param studentName
     */
    public void borrowBook(int id,String studentName){
        try {
            Validator.validForBorrowing(id);
            Book book = DataStore.booksById.get(id);
            book.setIsBorrowed(true);
            book.setBorrowedBy(studentName);
            book.setBorrowedOn(LocalDate.now());
           DataStore.borrowedBooksSorted.add(book);
            DataStore.history.add(new BorrowRecord(id, studentName, LocalDate.now(), ActionType.BORROW.name()));
            System.out.println("Successfully Student " + studentName + " borrowed the book" + book.getTitle());
        }catch(LibraryException e){
            System.out.println(e.getMessage());
        }
}
    /**
     * Returning book
     * @param bookId
     */
    public void returnBook(int bookId){
        try {
            Validator.validForReturning(bookId);
            Book book = DataStore.booksById.get(bookId);
            DataStore.history.add(new BorrowRecord(bookId, book.getBorrowedBy(), LocalDate.now(), ActionType.RETURN.name()));
            DataStore.borrowedBooksSorted.remove(book);
            book.setIsBorrowed(false);
            book.setBorrowedBy(null);
            book.setBorrowedOn(null);
            System.out.println("Book " + book.getTitle() + "returned successfully");
        } catch (LibraryException e){
            System.out.println(e.getMessage());
        }
}
}


