package com.kodnest.fifthhibernateprojectt;



import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name, email, phone:");
        KodnestStudent kodnestStudent =
         new KodnestStudent(sc.next(), sc.next(), sc.next());

        System.out.println("Enter city, street, state, zipcode:");
        Address address =
                new Address(sc.next(), sc.next(), sc.next(), sc.next());

        kodnestStudent.setAddress(address);   // FIXED

        SessionFactory factory =
                new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        Session session = factory.openSession();
        Transaction t = session.beginTransaction();

        session.persist(kodnestStudent);      // FIXED

        t.commit();
        session.close();
        factory.close();
    }
}