package springioc.annotationconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Baby {
	
    // @Autowired : It Will Perform Dependency Injection, Means It Will Inject The Object Of One Class Into Another Class
	
	@Autowired
	Icecream i;
	
	void eat() {
		i.open();
	}
}
