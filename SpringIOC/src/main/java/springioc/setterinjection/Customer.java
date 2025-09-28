package springioc.setterinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {
	
	Laptop l;
	
	@Autowired
	public void setLaptop(Laptop l) {  // Setter Injection
		this.l = l;
	}
	
	void buy() {
		l.get();
	}
}
