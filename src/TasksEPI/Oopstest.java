package TasksEPI;

public class Oopstest {
	class Employee {
	    int employeeId;
	    String employeeName;
	    double basicSalary;

	    Employee(int employeeId, String employeeName, double basicSalary) {
	        this.employeeId = employeeId;
	        this.employeeName = employeeName;
	        this.basicSalary = basicSalary;
	    }
	    double calculateSalary() {
	        return basicSalary;
	    }
	    int getBonusPercentage() {
	        return 0;
	    }
	    void displayDetails() {
	        System.out.println("Employee ID   : " + employeeId);
	        System.out.println("Employee Name : " + employeeName);
	        System.out.println("Basic Salary  : " + basicSalary);
	        System.out.println("Bonus         : " + getBonusPercentage() + "%");
	        System.out.println("Total Salary  : " + calculateSalary());
	    }
	}
	class Developer extends Employee {

	    Developer(int employeeId, String employeeName, double basicSalary) {
	        super(employeeId, employeeName, basicSalary);
	    }
	    @Override
	    double calculateSalary() {
	        return basicSalary + (basicSalary * 20 / 100);
	    }
	    @Override
	    int getBonusPercentage() {
	        return 20;
	    }
	}

	class Manager extends Employee {

	    Manager(int employeeId, String employeeName, double basicSalary) {
	        super(employeeId, employeeName, basicSalary);
	    }

	    @Override
	    double calculateSalary() {
	        return basicSalary + (basicSalary * 30 / 100);
	    }
	    @Override
	    int getBonusPercentage() {
	        return 30;
	    }
	}
	public class EmployeeSalaryManagementSystem {
	    public static void main(String[] args) {
	        Employee e1 = new Developer(101, "Ravi", 50000);
	        Employee e2 = new Manager(102, "Rahul", 60000);
	        System.out.println("----- Developer Details -----");
	        e1.displayDetails();
	        System.out.println();
	        System.out.println("----- Manager Details -----");
	        e2.displayDetails();
	    }
	}

}
