package springiocdi.cpac;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestBaby {
	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("MyConfig.xml");
		Baby b = (Baby)ac.getBean("b");
		b.eat();
	}
}
