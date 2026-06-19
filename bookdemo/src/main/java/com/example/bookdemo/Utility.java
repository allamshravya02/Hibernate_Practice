package com.example.bookdemo;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

public class Utility {
private static SessionFactory
SessionFactory = new Configuration().configure().addAnnotatedClass(Book.class).buildSessionFactory();

public static SessionFactory getSessionFactory() {
return SessionFactory;
}

}