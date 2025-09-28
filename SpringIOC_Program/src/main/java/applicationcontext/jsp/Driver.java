package applicationcontext.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
//		ApplicationContext ac = new ClassPathXmlApplicationContext("MyConfig.xml");
		
//		Customer c = (Customer)ac.getBean("cst");
//		c.name();
//		
//		Shop s = (Shop)ac.getBean("sh");
//		s.salary();
		
		ConfigurableApplicationContext cac = new ClassPathXmlApplicationContext("MyConfig.xml");
		cac.close();
		
	}
}
