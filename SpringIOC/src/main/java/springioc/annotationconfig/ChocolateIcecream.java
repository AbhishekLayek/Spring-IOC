package springioc.annotationconfig;

import org.springframework.stereotype.Component;

@Component
public class ChocolateIcecream implements Icecream{

	public void open() {
		System.out.println("Baby Eating Chocolate Icecream");
	}
	
}
