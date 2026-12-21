package CustomException;

public class Paasword {
	static void checkLength(String pwd){
		if(pwd.length()<8) {
			throw new InvalidPassword("the length must be at least 8 character");	
		}
		System.out.println("login successfully");
	}
	public static void main(String[] args){
		try {
		checkLength("java");
		}catch (Exception e) {
		System.out.println(e.getMessage());
		}
		System.out.println("afshfkd:");
	}
	
	
	
}
