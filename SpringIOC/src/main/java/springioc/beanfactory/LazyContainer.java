package springioc.beanfactory;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class LazyContainer {
	public static void main(String[] args) {
		// BeanFactory Is Called Lazy Container, Because As Soon As We Load The xml File It'll Not Create The Object.
		// When We Invoke getBean() Method Then Only It Will Create The Object.
		// We Know That When Object Is Created Then Constructor Will Get Called Or Invoked.
		// If We Run The Program Then Constructor Of The Food Class Will Get called, Which Will print 'Work Object Is Created'
		
		ClassPathResource cpr = new ClassPathResource("BeanFactoryConfig.xml");
		BeanFactory bf = new XmlBeanFactory(cpr);
		Work w = (Work)bf.getBean("work");
	}
}
