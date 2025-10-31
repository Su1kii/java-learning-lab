package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student s1=new Student();
        s1.setsName("Stacy");
        s1.setRollNo(107);
        s1.setsAge(21);

//        Configuration cfg =  new Configuration();
//        cfg.addAnnotatedClass(Student.class);
//        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory(); //cfg.buildSessionFactory();

        Session session = sf.openSession();

        session.find(Student.class, 102);

//        Transaction transaction = session.beginTransaction();

        session.persist(s1);

//        transaction.commit();
        session.close();
        sf.close();

        System.out.println(s1);

    }
}