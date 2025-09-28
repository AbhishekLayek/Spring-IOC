/* @Component : It Will Indicates The Container To Create The Object
 * @Primary : If The Class Annotated with @primary, Then Primarily Its Object Will Be Created. 
*/

package springioc.annotationconfig;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ButerScotchIcecream implements Icecream{

	public void open() {
		System.out.println("Baby Eating Buterscoth Icecream");
	}

}
