package beanfactory.jsp;

/*
   Singelton Class: A Class Which Can Provide Only One Object Is Called As Singelton Class.
   
   # Creation Of Singelton class:
   
   1. Create private constructor
   2. Create private static reference variable
   3. Create public static mathod
 */

public class Singelton {
	private Singelton() {
		
	}
	
	private static Singelton singelton = null;
	
	public static Singelton getSingelton() {
		
		if(singelton == null) {
			singelton = new Singelton();
		}
		
		return singelton;
	}
}
