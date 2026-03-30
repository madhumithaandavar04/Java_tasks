package com.validation;
import com.exception.LibraryException;
import com.model.Book;
import com.repository.DataStore;

/**
 * Validator validates the input
 */
public class Validator {
    /**
     * validate book details input
     * @param title
     * @param author
     * @param category
     * @throws LibraryException
     */
    public static void  validateBookDetails(String title, String author, String category)  throws LibraryException{
            if(isInValid(title)){
                throw new LibraryException("Book title is required");
            }
            if(isInValid(author)){
                throw new LibraryException("Auhtor name is required");
            }
            if(isInValid(category)){
                throw new LibraryException("Category is required");
            }
        }
    /**
     * check if the book is present
     * @param id
     * @throws LibraryException
     */
    public static void validateId(int id) throws
        LibraryException{
            if(!DataStore.getDB().booksById.containsKey(id)){
                throw new LibraryException("Book not found . "+id+" not exist.");
            }
        }
    /**
     * validate string input
     * @param input
     * @return boolean
     */
    private static boolean isInValid(String input){
        return input==null||input.trim().isEmpty();
    }
    /**
     * validate if a book can borrow
     * @param id
     * @throws LibraryException
     */
    public static void validForBorrowing(int id) throws
        LibraryException{
            validateId(id);
            Book book=DataStore.getDB().booksById.get(id);
            if(book.isBorrowed()){
                throw new LibraryException("Access denied : This book is already borrowed.");
            }
        }
    /**
     * validate if the book is valid for return
     * @param id
     * @throws LibraryException
     */
    public static void validForReturning(int id) throws
        LibraryException{
            validateId(id);
            Book book=DataStore.getDB().booksById.get(id);
            if(!book.isBorrowed()){
                throw new LibraryException("Access denied : This book is not borrowed.");
            }
    }
}
