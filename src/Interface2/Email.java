package Interface2;

public class Email  implements Notification{
	public void sendNotification(String msg) {
		System.out.println("Email notification:"+msg);
	}
}
