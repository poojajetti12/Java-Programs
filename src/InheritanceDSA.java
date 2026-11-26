
public class InheritanceDSA {
	
class SuperDemo{
	int salary=600000;
	
	public void getSalary(int salary) {
		salary=400000;
		System.out.println("my parent local salary:"+salary);
		System.out.println("my parent global salary:"+this.salary);
		this.m1();
	}
	
	public void m1() {
		System.out.println(" I am parent m1 method");
	}
}
public class This extends SuperDemo{
	int salary = 30000;
	public void getsalary(int salary) {
		salary=10000;
		System.out.println("my local salary:"+salary);
		System.out.println("my global salary:"+this.salary);
		System.out.println(this);
		this.m1();
		super.getSalary(50000);
	}
	public static void main(String[]args) {
		This obj = new This();
		obj.getSalary();	
	}
}
}
