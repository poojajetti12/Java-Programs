package CustomException;

public class InvalidPassword extends RuntimeException{
	InvalidPassword(String msg){
		super(msg);
	}
	
	
}
