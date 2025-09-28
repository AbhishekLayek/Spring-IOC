package springioc.setterinjection;

import org.springframework.stereotype.Component;

@Component
public class Dell implements Laptop{

	public void get() {
		System.out.println("Customer Bought Dell Laptop");
	}
	
}
