package Encapusulation;

public class MainClass {

	public static void main(String[] args) {
		 Student s = new Student();

	        s.setId(101);
	        s.setName("Ram");
	        s.setMarks(85.5);

	        System.out.println("Student ID: " + s.getId());
	        System.out.println("Student Name: " + s.getName());
	        System.out.println("Student Marks: " + s.getMarks());
	}

}
