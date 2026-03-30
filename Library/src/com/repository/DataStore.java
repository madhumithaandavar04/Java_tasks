package com.repository;

import com.model.BorrowRecord;
import java.util.*;
import com.model.Book;

/**
 * Datastore have the datastructures to store the data collection
 */
public class DataStore {
    private static final DataStore db=new DataStore();
    public static Map<Integer,Book> booksById=new HashMap<>();
    public static Map<String,Set<Integer>> bookIdsByCategory=new LinkedHashMap<>();
    public static TreeSet<Book> borrowedBooksSorted=new TreeSet<>(Comparator.comparing(Book::getBorrowedOn).reversed());
    public static List<BorrowRecord> history=new ArrayList<>();
    public static LinkedList<Integer> recentlyViewed =new LinkedList<>();

    private DataStore(){
    }
    /**
     * get the datastore db
     * @return Datastore
     */
    public static DataStore getDB(){
        return DataStore.db;
    }
}
