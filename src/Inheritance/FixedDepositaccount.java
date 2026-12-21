package Inheritance;

class Bankaccount {
	static double amount;
	double interest;
	public void calculateinterest(double amount) {
		System.out.println("Bankamount:"+amount);
	}
}
	class Savingaccount extends Bankaccount{
		@Override
		public void calculateinterest(double amount) {
			interest=amount*4/100;
			System.out.printf("Savingamount:Rs.%.0f%n",+interest);	
		}
	}
	class Currentaccount extends  Bankaccount{
		@Override
		public void calculateinterest(double amount) {
			interest=amount*2/100;
			System.out.printf("Currentaccount:Rs.%.0f%n",+interest);
		}
	}
public class FixedDepositaccount extends  Bankaccount{
		@Override
		public void calculateinterest(double amount) {
			interest=amount*7/100;
			System.out.printf("FixedDepositaccount:Rs.%.0f%n",+interest);
		}
	
	public static void main(String[] args) {
		 Bankaccount [] account=new  Bankaccount[3];
		 account[0]=new Savingaccount();
		 account[1]=new Currentaccount();
		 account[2]=new FixedDepositaccount();
		 amount=10000;
		for(int i=0;i<account.length;i++) {
			account[i].calculateinterest(amount);
		}	
	}
}
