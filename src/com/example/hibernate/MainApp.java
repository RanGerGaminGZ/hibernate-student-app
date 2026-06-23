package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student + Course");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            // ================= ADD =================
            if (choice == 1) {

                try {
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();

                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Course DOB (yyyy-MM-dd): ");
                    String dobStr = sc.nextLine();

                    Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);

                    Session session = HibernateUtil.getSessionFactory().openSession();
                    Transaction tx = session.beginTransaction();

                    // 🔥 Check duplicate student
                    Student existing = session.get(Student.class, sid);

                    if (existing != null) {
                        System.out.println("❌ Student ID already exists!");
                    } else {

                        Student student = new Student(sid, sname);
                        Course course = new Course(cid, cname, dob);

                        student.setCourses(Arrays.asList(course));

                        session.save(course);
                        session.save(student);

                        System.out.println("✅ Saved successfully!");
                    }

                    tx.commit();
                    session.close();

                } catch (Exception e) {
                    System.out.println("❌ Error: " + e.getMessage());
                }
            }

            // ================= VIEW =================
            else if (choice == 2) {

                Session session = HibernateUtil.getSessionFactory().openSession();

                List<Student> list = session.createQuery("from Student", Student.class).list();

                System.out.println("\n--- Students ---");

                for (Student s : list) {
                    System.out.println(s.getId() + " - " + s.getName());

                    if (s.getCourses() != null) {
                        for (Course c : s.getCourses()) {
                            System.out.println("   → " + c.getName() + " (DOB: " + c.getDob() + ")");
                        }
                    }
                }

                session.close();
            }

            // ================= DELETE =================
            else if (choice == 3) {

                System.out.print("Enter Student ID to delete: ");
                int sid = sc.nextInt();

                Session session = HibernateUtil.getSessionFactory().openSession();
                Transaction tx = session.beginTransaction();

                Student s = session.get(Student.class, sid);

                if (s != null) {
                    session.delete(s);
                    System.out.println("✅ Student deleted!");
                } else {
                    System.out.println("❌ Student not found!");
                }

                tx.commit();
                session.close();
            }

            // ================= EXIT =================
            else if (choice == 4) {
                System.out.println("Exiting... 👋");
                break;
            }

            else {
                System.out.println("❌ Invalid choice!");
            }
        }

        sc.close();
    }
}