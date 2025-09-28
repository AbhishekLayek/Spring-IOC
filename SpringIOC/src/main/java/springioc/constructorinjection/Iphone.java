package springioc.constructorinjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Iphone implements Mobile{

	public void get() {
		System.out.println("Customer Bought Iphone");
	}
	
}
