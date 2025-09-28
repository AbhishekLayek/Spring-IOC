package beanfactory.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Driver {
	public static void main(String[] args) {
		Resource r = new ClassPathResource("MyConfig.xml");
		BeanFactory b = new XmlBeanFactory(r);   // Deprecated Way Of Creating The IOC Container
		
		Student s = (Student)b.getBean("stu");
		System.out.println(s);   // Fully Qualtified Path for object s: com.jsp.Student@15d0c81b
		
		// Spring Will Create Object Or Bean Only Once.Thatswhy It IS Called Singelton Class.
		// If We Want To Create The Object Again We'll Get The Previous Object.
		Student s1 = (Student)b.getBean("stu");
		System.out.println(s1); // Fully Qualtified Path for object s1: com.jsp.Student@15d0c81b
		s.m1();
	}
}
