package springioc.applicationcontext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mobile {
	public static void main(String[] args) {
		/* ApplicationContext Will Create The Object, But For Which Classes We Want To Create The Object For That 
		 * Someone Should Pass The Information And This Information Will Send By xml File.
		*/
		ApplicationContext ac = new ClassPathXmlApplicationContext("ApplicationContextConfig.xml");
		
		// We Have To Pass The Id Which Tells For Which Particular Class We Want Object
		// By Default getBean() Method Will Return Object Of Object Class Type, So We Have To DownCast.
		MusicPlayer mp = (MusicPlayer)ac.getBean("mp");
		
		mp.startMusic();
	}
}
