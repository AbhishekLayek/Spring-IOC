package springioc.fieldinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {
	
	// @Autowired : It Is Used For dependency Injection.
	
	@Autowired
	Car c;    // Field Injection
	
	void buy() {
		c.get();
	}
}
