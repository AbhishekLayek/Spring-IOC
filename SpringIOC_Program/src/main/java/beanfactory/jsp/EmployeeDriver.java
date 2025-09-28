package beanfactory.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class EmployeeDriver {
	public static void main(String[] args) {
		Resource r = new ClassPathResource("MyConfig.xml");
		BeanFactory b = new XmlBeanFactory(r);
		
		Employee e = (Employee)b.getBean("emp");
		e.Salary();
	}
}
