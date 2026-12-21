package CustomException;

public class Studentattendence {
	static double attendence=65;
	static void checkpercentage(double percent) throws FinalExam{
		if(percent<75) {
			throw new FinalExam("Attendence is below 75%.not eligible for exam");
			
		}
		System.out.println("eligible for the exam");
	}
public static void main(String[]args) {
	try {
		checkpercentage(attendence);
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
	System.out.println(55);
}
}