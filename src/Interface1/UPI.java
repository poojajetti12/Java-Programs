package Interface1;

public class UPI implements PaymentGateWay {
public void Payment(double amount) {
		System.out.println("paying using UPI pin:"+amount);
	}
}
