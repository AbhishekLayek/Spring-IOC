package springiocdi.cpac;

public class Baby {
	private Icecream i;
	
	// Setter Injection 
	
/*	public void setIcecream(Icecream i) {
		this.i = i;
	}
*/	
	
	// Constructor Injection 
	
	Baby(Icecream i){
		this.i = i;
	}
	
	void eat() {
		i.open();
	}
}
