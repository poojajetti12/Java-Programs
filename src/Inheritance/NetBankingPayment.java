package Inheritance;
 class Payment {
	int payment;
	public void processPayment(double amount) {
		System.out.println("processing payment:"+amount);
	}
	}
 class UPIPayment extends Payment {
	@Override
	public void processPayment(double amount) {
		System.out.println("processing UPIPayment:"+amount);
	}
}
 class CreditcardPayment extends Payment{
	@Override
	public void processPayment(double amount) {
		System.out.println("processing credit card payment:"+amount);
	}
}
public class NetBankingPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing netbanking payment: " + amount);
    }
    public static void main(String[] args) {
        Payment pm1 = new Payment();
        Payment pm2 = new CreditcardPayment();
        Payment pm3 = new NetBankingPayment();
        pm1.processPayment(5000);
        pm2.processPayment(5000);
        pm3.processPayment(5000);
    }
}