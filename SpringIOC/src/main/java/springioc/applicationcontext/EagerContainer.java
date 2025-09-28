package springioc.applicationcontext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EagerContainer {
	public static void main(String[] args) {
		// ApplicationContext Is Called Eager Container, Because As Soon As We Load The xml File It'll Create The Object
		// We Know That When Object Is Created Then Constructor Will Get Called Or Invoked.
		// If We Run The Program Then Constructor Of The Food Class Will Get called, Which Will print 'Food Object Is Created'
		ApplicationContext ac = new ClassPathXmlApplicationContext("ApplicationContextConfig.xml");
	}
}
