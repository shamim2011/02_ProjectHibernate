package Hibernate_02_pac._ProjectHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class App 
{
    public static void main( String[] args )
    {
    	// Configuration
    	Configuration cfg= new Configuration();
    	// configure
    	cfg.configure();
    	// session factory
    	SessionFactory factory=cfg.buildSessionFactory();
    	// session
    	Session session=factory.openSession();
    	// transactions
    	Transaction tr=session.beginTransaction();
    	
    	Student st=new Student(11,"Amit",78);
    	session.save(st);
    	tr.commit();
    	
    	
        System.out.println( "Student object is created and saved" );
    }
}
