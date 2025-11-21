package com.numbergame;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ReverseNumberGuessingGameHibernate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Reverse Number Guessing Game!");
        System.out.println("Think of a number in your mind.");

        System.out.print("Multiply by 2 and enter result: ");
        int result1 = sc.nextInt();

        System.out.print("Add 10 and enter new result: ");
        int result2 = sc.nextInt();

        int originalNumber = (result2 - 10) / 2;

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(GameSession.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();

        try {
            session.beginTransaction();
            GameSession game = new GameSession(originalNumber, result1, result2, LocalDateTime.now());
            session.save(game);
            session.getTransaction().commit();
        } finally {
            factory.close();
        }

        sc.close();
    }
}
