package com.example.employeedemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class EmployeeDAO {

    private SessionFactory sessionf;

    public EmployeeDAO() {
        sessionf = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionf.openSession();
    }

    // INSERT
    public void save(Employee e) {
        Session s = getSession();
        Transaction tx = s.beginTransaction();

        s.persist(e);

        tx.commit();
        s.close();
    }

    // READ ONE
    public Employee getEmployee(int employeeId) {
        Session s = getSession();

        Employee e = s.get(Employee.class, employeeId);

        s.close();

        return e;
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        Session s = getSession();

        List<Employee> list =
                s.createQuery("from Employee", Employee.class)
                 .list();

        s.close();

        return list;
    }

    // UPDATE
    public void updateEmployee(int employeeId, String department) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

        Employee e = s.get(Employee.class, employeeId);

        if (e != null) {
            e.setDept(department);
            s.merge(e);
        }

        tx.commit();
        s.close();
    }

    // DELETEI
    public void deleteEmployee(int employeeId) {

        Session s = getSession();
        Transaction tx = s.beginTransaction();

        Employee e = s.get(Employee.class, employeeId);

        if (e != null) {
            s.remove(e);
        }

        tx.commit();
        s.close();
    }
}
