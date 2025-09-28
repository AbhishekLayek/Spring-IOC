package springioc.setterinjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class HP implements Laptop{

	public void get() {
		System.out.println("Customer Bought HP Laptop");
	}
	
}
