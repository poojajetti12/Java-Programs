package Interface1;

public class CreditCard implements PaymentGateWay {
public void Payment(double amount) {
		System.out.println("paying using credit card:"+amount);
	}
}
