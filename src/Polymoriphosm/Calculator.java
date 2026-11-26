package Polymoriphosm;

public class Calculator {
	int a;
	int b;
	public Calculator() {
		System.out.println("calculator open");
	}
	public Calculator(int a,int b) {	
		this.a=a;
		this.b=b;
	}
	//2 integer parameter method
	public void add(int a,int b) {
		System.out.println("2 integer parameter method");
		System.out.println(a+b);
	}
	//3 integer parameter method
	public void add(int a,int b,int c) {
		System.out.println("3 integer parameter method");
		System.out.println(a+b+c);
}
	//2 parameter method but 1 int and 1 double
	public void add(int a,double b) {
		System.out.println("2 parameter method but 1 int and 1 double");
		System.out.println(a+b);
	}
	public static void main(String[]args) {
		Calculator cal1=new Calculator();
		cal1.add( 20,40);
		cal1.add(30,40.0);
		cal1.add(20,80,90);
		
	}
}
