package OppConcept;

public class EmployeeInsta {
	int eId;
	String eName;
	 static String deptName;

	static {
		deptName="java";
		System.out.println("static block is executed");
	}
	{
	System.out.println("instance block is executed");
	System.out.println("employee registration started");
	}
	public static void main(String[] args) {
//		EmployeeInsta e1 = new EmployeeInsta();
//		e1.eId=101;
//		e1.eName="ram";
//		System.out.println(e1.eId+" "+ e1.eName+" "+ deptName);
//		
		EmployeeInsta e2 = new EmployeeInsta();
		e2.eId=102;
		e2.eName="sam";
		System.out.println(e2.eId+" "+ e2.eName+" "+ deptName);
		 
		EmployeeInsta e3=e2;
		

	}

	}
