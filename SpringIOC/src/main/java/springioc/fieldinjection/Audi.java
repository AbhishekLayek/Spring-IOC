package springioc.fieldinjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Audi implements Car{
	public void get() {
		System.out.println("Customer Bought Audi");
	}
}
