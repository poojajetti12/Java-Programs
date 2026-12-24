package Constructors;
//Employee payroll system
public class ParameterizedConstructor {
int empid;
String empname;
String dept;
int salary;
//parameterized constructor
public ParameterizedConstructor(int empid,String empname,String dept,int salary) {
	this.empid=empid;
	this.empname=empname;
	this.dept=dept;
	this.salary=salary;
}
public void display() {
	System.out.println("empid:"+empid);
	System.out.println("empname:"+empname);
	System.out.println("dept:"+dept);
	System.out.println("salary:"+salary);
	System.out.println();
}
	public static void main(String[] args) {
		ParameterizedConstructor e1=new ParameterizedConstructor(101,"Ravi","HR",35000);
		ParameterizedConstructor e2=new ParameterizedConstructor(102,"priya","Developer",55000);
		ParameterizedConstructor e3=new ParameterizedConstructor(103,"kiran","Testing",42000);
		
		e1.display();
		e2.display();
		e3.display();
	}

}
