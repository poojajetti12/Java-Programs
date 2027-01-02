package FunctionalInterface;



@FunctionalInterface
interface Calculator{
	void add(int a,int b);
	
}
//static void m1() {
//	System.out.println("static method");
//	}
public class Functionalinterface {

	public static void main(String[] args) {
		
		Calculator c1=(a,b)->{System.out.println(a+b);};
		c1.add(10,20);

	}

}
