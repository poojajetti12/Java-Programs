package ClassObjectex;
import ClassObjectex.Emp;
public class Emp {
	int empid;
	String empname;
	int salary;	
 //static block
	 static {
		String companyname=("ABC Technologies");
		System.out.println("Company information loaded");
	 }
	 //instance block
	 {
		System.out.println("Employee Object created"); 
	 }
	 
	public static void main(String[] args) {
		//Emp 1
		Emp e1=new Emp();
		e1.empid=101;
		e1.empname="Rahul";
		e1.salary=45000;
		
		//emp2
		Emp e2=new Emp();
		e2.empid=102;
		e2.empname="Sneha";
		e2.salary=52000;
		
		//emp3
		Emp e3=new Emp();
		e3.empid=103;
		e3.empname="Arjun";
		e3.salary=60000;
		//display emp details
		System.out.println("\nEmp details:");
		System.out.println("Emp 1");
		System.out.println(e1.empid+" "+e1.empname +" "+e1.salary);
		System.out.println("Emp 2");
		System.out.println(e2.empid+" "+e2.empname+" "+e2.salary);
		System.out.println("Emp 3");
		System.out.println(e3.empid+" "+e3.empname+" "+e3.salary);
		
	}

}
