package Utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class product_utility {

	private product_utility() {
		
	}
		private static SessionFactory sessionFactory;
		
		public static SessionFactory getSessionFactory() {
			if(sessionFactory==null) {
				
				sessionFactory=new Configuration().configure("product.cfg.xml").buildSessionFactory();
				
			}
			return sessionFactory;
			
			
		}

		public static void shutdown() {
			// TODO Auto-generated method stub
			
		
	}
}
