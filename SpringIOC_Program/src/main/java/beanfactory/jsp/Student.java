package beanfactory.jsp;

public class Student {
	
	// Even Though Student Constructor  IS Private Spring Will Internally Change This Private Access Specifier To Public
	// And Spring Will Create The Object Or Bean
	private Student() {
		System.out.println("Private Component For Student");
	}
	public void m1() {
		System.out.println("Method 1");
	}
}
