package com.example.Hybernate_normal;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.klu.entity.StudentEntuty;
public class App {
    public static void main(String[] args) {
    	SessionFactory sf = new Configuration().configure().buildSessionFactory();
       Session s = sf.openSession();
       Transaction tx = s.beginTransaction();
       StudentEntuty st = new StudentEntuty();
       st.setId(14);
       st.setName("Veera");
       //insertion
       s.save(st);
       //getting a record
       StudentEntuty st1 = s.get(StudentEntuty.class,14);
       System.out.println("Student Id is: "+st1.getId()+" Student name is: "+st1.getName());
       //Update a record
       //st1.setName("Veera");
       //s.update(st1);
       //delete
       //s.delete(st1);
       //tx.commit();
       //s.close();
       //sf.close();
       //System.out.println("Completed all crud operations");
       
    }
}