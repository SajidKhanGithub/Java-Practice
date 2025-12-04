package com.nt.test;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.nt.entity.Product;

public class SaveObjectTest {

	public static void main(String[] args) {
		
		Configuration cfg = null;
		SessionFactory factory = null;
		Session ses = null;
		Product prod = null;
		Transaction tx=null;
		boolean flag=false;
		//Activate Hibernate f/w (Bootstrap hibernate)
		cfg = new Configuration();
		//supply hiberante cfg file as input file
		cfg.configure("com/nt/cfgs/hibernate.cfg.xml");
		//build Session Factory
		factory=cfg.buildSessionFactory();
		//open Session
		ses=factory.openSession();
		//create entity obj to save with DB s/w
		prod=new Product();
		prod.setPid(446);prod.setPname("Table");prod.setPrice(6000);prod.setQty(1);
        
		try {
			tx=ses.beginTransaction();    //internally calls  con.setAutoCommit(false) to begin the Tx
			//save object
			ses.save(prod);
			flag=true;
		}
		catch(HibernateException he){
			he.printStackTrace();
			flag=false;
		}
		finally {
			//commit or roll back tx
			if(flag==true) {
				tx.commit(); //internally calls con.commit()
				System.out.println("Object is saved");
			}
			else
				tx.rollback(); //internally calls con.rollback()
			
			//close  session object
		    ses.close();
		    //close SessionFactroy
			factory.close();
		}//finally
		
	}//main

}//class
