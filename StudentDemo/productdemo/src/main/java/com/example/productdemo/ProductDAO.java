package com.example.productdemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ProductDAO {

    private SessionFactory sessionf;

    public ProductDAO() {
        sessionf = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionf.openSession();
    }

    // INSERT
    public void save(Student st) {
        Session s = getSession();
        Transaction tx = s.beginTransaction();

        s.persist(st);

        tx.commit();
        s.close();
    }

    // READ ONE
    public Student getStudent(int id) {
        Session s = getSession();

        Student st = s.get(Student.class, id);

        s.close();

        return st;
    }

    // READ ALL
    public List<Student> getAllStudents() {
        Session s = getSession();

        List<Student> list =
                s.createQuery("from Student", Student.class)
                 .list();

        s.close();

        return list;
    }

    // UPDATE
    public void updateStudent(int id, String course) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

        Student st = s.get(Student.class, id);

        if (st != null) {
            st.setCourse(course);
            s.merge(st);
        }

        tx.commit();
        s.close();
    }

    // DELETE
    public void deleteStudent(int id) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

        Student st = s.get(Student.class, id);

        if (st != null) {
            s.remove(st);
        }

        tx.commit();
        s.close();
    }
}
