package CustomExceptionPractice;

public class InvaildAge {
	static int age=18;
	static void checkage(int age) throws Vaildage{
		if(age<18) {
			throw new Vaildage("not eligible for vote age must be 18 above");
		}
		else {
			System.out.println("eligible for vote");
		}
	}
	public static void main(String[] args){
		try {
			checkage(age);
		}
		catch(Vaildage e) {
			System.out.println(e.getMessage());
		}
		
	}

}
