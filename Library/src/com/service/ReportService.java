package com.service;
import com.model.BorrowRecord;
import java.time.LocalDate;
import java.util.Comparator;
import com.repository.DataStore;
import java.util.Map;
import com.model.Book;
import java.util.stream.Collectors;

/**
 * Report services have methods to print various queries
 */
public class ReportService {
    /**
     * available books
     */
    public void showAvailableBooks() {
    System.out.println("---------Available books---------");
    DataStore.booksById.values().stream().filter(book -> !book.isBorrowed()).sorted(Comparator.comparing(Book::getTitle)).forEach(System.out::println);
}
    /**
     * borrowed books list
     */
    public void showBorrowedBooks(){
    System.out.println("---------Borrowed books---------");
    DataStore.borrowedBooksSorted.forEach(System.out::println);
}
    /**
     * category wise books count
     */
public void showCategoryCounts(){
    System.out.println("---------Category and its count---------");
    Map<String,Long> counts=DataStore.booksById.values().stream().collect(Collectors.groupingBy(Book::getCategory,Collectors.counting()));
    counts.forEach((k,v)->System.out.println(k+"has : "+v+" books."));
}
    /**
     * top 3 most borrowed books
     */
    public void showTop3Books(){
    System.out.println("---------Top3 Borrowed books---------");
 DataStore.history.stream().filter(r->"BORROW".equalsIgnoreCase(r.getAction())).collect(Collectors.groupingBy(BorrowRecord::getBookId,Collectors.counting())).entrySet().stream().sorted(Map.Entry.<Integer,Long>comparingByValue().reversed()).limit(3).forEach(entry->System.out.println(entry.getKey()+":"+entry.getValue()));
}
    /**
     * Students borrowing at least 2 books
     */
public void studentsBorrowedAtLeast2Books(){
    System.out.println("-----------Students borrowed at least 2 books------------");
    DataStore.history.stream().filter(h->"BORROW".equalsIgnoreCase(h.getAction())).collect(Collectors.groupingBy(BorrowRecord::getStudent,Collectors.counting())).entrySet().stream().filter((entry)->{return entry.getValue()>=2;}).forEach(e->{
        System.out.println(e.getKey());
    });
}
    /**
     *Borrowed between date range
     * @param fromDate
     * @param toDate
     */
    public void borrowedBetweenDates(LocalDate fromDate,LocalDate toDate){
    System.out.println("-------Books borrowed between :"+fromDate+" - "+toDate+"--------");
    DataStore.history.stream().filter(r->"BORROW".equalsIgnoreCase(r.getAction())).filter(r->!r.getDate().isBefore(fromDate)&&!r.getDate().isAfter(toDate)).forEach(h->{ Book book=DataStore.booksById.get(h.getBookId());System.out.println("Book name:"+book.getTitle()+"\nBook id"+book.getId()+"\n"+"Borrowed by:"+h.getStudent()+"Borrowed on:"+h.getDate());});
}
}


