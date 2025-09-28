package beanfactory.jsp;

public class AccessSingelton {
	public static void main(String[] args) {
		Singelton s1 = Singelton.getSingelton();
		System.out.println(s1);   // Fully Qualified Path For s1 : com.jsp.Singelton@76ed5528
		
		Singelton s2 = Singelton.getSingelton();
		System.out.println(s2);  // Fully Qualified Path For s2 : com.jsp.Singelton@76ed5528
	}
}
