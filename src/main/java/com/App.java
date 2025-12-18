package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
//       Student s=new Student();
//       s.setStu_id(4);
//       s.setStu_name("venkata reddy");
//       s.setStu_course("ECE");
//       s.setStu_address("hyderbad");
//       s.setStu_mobile_num(8999548919l);
       
      // crud operations 
 //1.insertion operation
       
//       SessionFactory factory=new Configuration().addAnnotatedClass(com.Student.class).configure("hibernate.cfg.xml").buildSessionFactory();
//       Session session=factory.openSession();
//       session.persist(s);
//       Transaction t=session.beginTransaction();
//       t.commit();
//       session.close();
//        factory.close();
       
       
  //2.selection operation
//       
//      SessionFactory factory=new Configuration().addAnnotatedClass(com.Student.class).configure().buildSessionFactory();
//     Session session=factory.openSession();
//     Student student= session.get(Student.class,1);
//     System.out.println(student);
//      session.close();
//      factory.close();
    
  //3.updation operation 
  //change where we want in setter method it will updated
      
//      
//     SessionFactory factory=new Configuration().addAnnotatedClass(com.Student.class).configure("hibernate.cfg.xml").buildSessionFactory();
//    Session session=factory.openSession();
//    session.merge(s); 
////    session.update(s);//we can use update or merge method also for updation
//    Transaction t=session.beginTransaction();
//    t.commit();
//    session.close();
//     factory.close();
       
  //4.deletion operation
       
       SessionFactory factory=new Configuration().addAnnotatedClass(com.Student.class).configure("hibernate.cfg.xml").buildSessionFactory();
     Session session=factory.openSession();
     Student s1=session.get(Student.class,4);
     session.delete(s1);  //delete method will delete the object in this case first we need to select one row as a object then delete 
     Transaction t=session.beginTransaction();
     t.commit();
     session.close();
      factory.close();
    }
}
