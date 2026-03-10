package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();

        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            insertInvoices(sessionFactory);
            viewAllInvoices(sessionFactory);
        }
    }

    private static void insertInvoices(SessionFactory sessionFactory) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            session.persist(new Invoice("Laptop Purchase", LocalDate.of(2026, 3, 1), "PAID", "Ravi Kumar", 68500.00));
            session.persist(new Invoice("Office Chairs", LocalDate.of(2026, 3, 3), "PENDING", "Sneha Reddy", 23500.00));
            session.persist(new Invoice("Printer Service", LocalDate.of(2026, 3, 5), "PAID", "Arjun Rao", 4800.00));

            transaction.commit();
            System.out.println("Invoice records inserted successfully.");
        }
    }

    private static void viewAllInvoices(SessionFactory sessionFactory) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "from Invoice i order by (i.id + ?1)";
            Query<Invoice> query = session.createQuery(hql, Invoice.class);
            query.setParameter(1, 0);

            List<Invoice> invoices = query.list();
            System.out.println();
            System.out.println("All invoices using HQL without WHERE clause:");
            for (Invoice invoice : invoices) {
                System.out.println(invoice);
            }
        }
    }
}
