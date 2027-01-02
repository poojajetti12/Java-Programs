package InnerClass;

class Employee{
	int empid=101;
	void display() {
		System.out.println("Employee class");
	}
	class Address{
		void getDetails() {
			System.out.println("it is address class");
		}
		
	}
}

public class InnerclassDemo {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.display();	
		Employee.Address add=emp.new Address();
		add.getDetails();
		}

	}

