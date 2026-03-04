package HibernateDemo.HIbernateDemo_S53;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;
import java.util.List;

public class App {
    public static void main(String[] args) {
      StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
      Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
      SessionFactory sf = md.getSessionFactoryBuilder().build();
      Session s = sf.openSession();
      org.hibernate.Transaction t;
      System.out.println("Example related to Sorting");
      //Create a Query Object
      Query q = s.createQuery("from Employee e order by e.regno ASC\n"
      		+ " ");
      List<Employee> l = q.list();
      for (Employee i : l)
      {
    	  System.out.println(i.getRegno()+" "+i.getFname()+"");
      }
      
      
      
      
      
      
      
      
      
      //List<Employee> l = q.list();
      //or(Employee i : l) {
      //System.out.println(i.getRegno()+ " " + i.getFname()+ " "+ i.getLname());
      //}
      //Invoke the transaction 
      //t = s.beginTransaction();
      //t.commit();
    }
}