package singelton;

public class AccessSingelton {
	public static void main(String[] args) {
		Singelton s1 = Singelton.getSingelton();
		System.out.println(s1);  // Fully Qualified Path For s1 : singelton.Singelton@76ed5528
		
		Singelton s2 = Singelton.getSingelton();
		System.out.println(s2);  // Fully Qualified Path For s2 : singelton.Singelton@76ed5528
	}
}
