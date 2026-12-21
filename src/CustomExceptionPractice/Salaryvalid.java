package CustomExceptionPractice;

public class Salaryvalid{
	static int salary=10000;
	static void checksalary(int salary)throws Invalidsalary{
		if(salary<=0) {
			throw new Invalidsalary("if the employee salry was less than zero");			
}
		else {
			System.out.println("employee salary:"+10000);
			System.out.println("greater than zero");
		}	
	}
	public static void main(String[]args) {
		try {
			checksalary(salary);
		}
		catch(Invalidsalary e) {
			System.out.println(e.getMessage());
		}
	}

}
