package Interface2;

public class SMS implements Notification{
	public void sendNotification(String msg) {
	System.out.println("SMS notification:"+msg);
}
}
