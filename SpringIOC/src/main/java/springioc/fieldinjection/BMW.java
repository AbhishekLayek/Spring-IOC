package springioc.fieldinjection;

import org.springframework.stereotype.Component;

@Component
public class BMW implements Car{
	public void get() {
		System.out.println("Customer Bought BMW");
	}
}
