package TasksEPI;
//Employee class
 class Employee{
	private int empid;
	private String empname;
	private int salary;
	
	public Employee(int empid,String empname,int salary) {
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
	}
	//GETTER METHOD
		public int getempid() {
			return empid;
		}
		public String getempname() {
			return empname;
		}
		public int getsalary() {
			return salary;
		}
		//SETTER MENTHOD
		public void setempid(int empid) {
			this.empid=empid;
		}
		public void setempname(String empname) {
			this.empname=empname;
		}
		public void setsalary(int salary) {
			this.salary=salary;
		}
		public void display() {
			System.out.println("empid:"+empid);
			System.out.println("empname:"+empname);
			System.out.println("salary:"+salary);
		}
		
}

//Developer subclass of employee
		class Developer extends Employee {
			String programminglang;
			String projectname;
		    public Developer(int empid,String empname,int salary,String programminglang,String projectname) {
			super(empid,empname,salary);
			this.programminglang=programminglang;
			this.projectname=projectname;
		}
		@Override
		public void display() {
			super.display();
			System.out.println("programminglang:"+programminglang);
			System.out.println("projectname:"+projectname);
		}
		}	
		
		
//Tester sub class of Employee
		
		class Tester extends Employee{
			String testingtool;
			String automationtype;
			public Tester(int empid,String empname,int salary,String programminglang,String projectname) {
				super(empid,empname,salary);
				this.testingtool=testingtool;
				this.automationtype=automationtype;
			}
			@Override
			public void display() {
				System.out.println("testingtool:"+testingtool);
				System.out.println("automationtype:"+automationtype);
			}
		}

//Ems Main class		
public class Ems{
	public static void main(String[] args) {
		Developer d=new Developer(201,"Anjali",65000,"Java","Online Banking System");
		Tester t=new Tester(202,"kiran",55000,"selenium","hybrid framework");
		
		System.out.println("..........Developer details........");
		d.display();
		System.out.println();
		
		System.out.println("............Tester details.......");
		t.display();
		
	}

}


		
	