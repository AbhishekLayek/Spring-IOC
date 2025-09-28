package springioc.constructorinjection;

import org.springframework.stereotype.Component;

@Component
public class Samsung implements Mobile{

	public void get() {
		System.out.println("Customer Bought Samsung Mobile");
	}
	
}
