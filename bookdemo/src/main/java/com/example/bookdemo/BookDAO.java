package com.example.bookdemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class BookDAO {

    private SessionFactory sessionf;

    public BookDAO() {
        sessionf = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionf.openSession();
    }

    // INSERT
    public void save(Book b) {
        Session s = getSession();
        Transaction tx = s.beginTransaction();

        s.persist(b);

        tx.commit();
        s.close();
    }

    // READ ONE
    public Book getBook(int bookId) {
        Session s = getSession();

        Book b = s.get(Book.class, bookId);

        s.close();

        return b;
    }

    // READ ALL
    public List<Book> getAllBooks() {
        Session s = getSession();

        List<Book> list =
                s.createQuery("from Book", Book.class)
                 .list();

        s.close();

        return list;
    }

    // UPDATE
    public void updateBook(int bookId, int price ) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

        Book e = s.get(Book.class,bookId);

        if (e != null) {
            e.setPrice(price);
            s.merge(e);
        }

        tx.commit();
        s.close();
    }

    // DELETEI
    public void deleteBook(int bookId) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

       Book e = s.get(Book.class, bookId);

        if (e != null) {
            s.remove(e);
        }

        tx.commit();
        s.close();
    }
}
