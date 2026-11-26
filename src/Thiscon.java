class Parentcon{
	public Parentcon() {
	this(39);
	System.out.println("parent default con:1");
}
	public Parentcon(int age) {
		this.m1();
		System.out.println("parent age is:2"+age);
	}
public class Thiscon extends Supercon {
	public Thiscon{
		this(34);
		System.out.println("I am default con of child 4:");
	}
	public Thiscon(int age) {
		this.m1();
		System.out.println("child param con 5:"+age);
	}
	public void m1(){
		System.out.println("Iam child of m1 :6");
	}

	public static void main(String[] args) {
		Thiscon tc=new Thiscon();
		This obj=new This()
	}

}
