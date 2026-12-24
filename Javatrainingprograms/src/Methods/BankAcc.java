package Methods;

public class BankAcc {
	double bal=1000;
    public double checkBalance() {
    	System.out.println("your balance is");
    	return bal;	
    }
    //no parameter no return type
    public void deposit(double amt) {
    	bal=bal+amt;
    	System.out.println("deposit successfully");
    }
    //no parameter with return type
    public double withDraw(double amt) {
    	bal=bal-amt;
    	return bal;
    }
    
	public void welcome() {
		System.out.println("welcome to bank");
	}
		public static void main(String[]args) {
        BankAcc bc=new BankAcc();
        bc.welcome();
        System.out.print(bc.checkBalance());
	}
}
