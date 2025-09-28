package springioc.constructorinjection;

import org.springframework.stereotype.Component;

@Component
public class Customer {
	Mobile m;
	
	Customer(Mobile m){
		this.m = m;
	}
	
	void buy() {
		m.get();
	}
}
