/* @Configuration : It Will Indicate That The Class Is A Configuration Class
 * @ComponentScan : It Will Indicate For Which Classes It Should Create The Object
 * basePackages : Here We Pass The Package name, So All The Classes Mentioned Inside This Package And Those
 * Classes Which Are Annotated With @Component, Container Will Create The Object
*/

package springioc.annotationconfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "springioc.annotationconfig")
public class MyConfig {

}
