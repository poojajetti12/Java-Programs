package Polymoriphosm;

public class MovieTicket {
	int ticket;
	boolean premium;
	double discount;
	int totalamt;
	int price;
	public void MovieTicket() {
	totalamt=ticket*200;
	}
	public int add(int ticket,boolean premium) {
		System.out.println("2 parameter method");
		if(premium==true) {
			return ticket*350;
		}
		 return 200*ticket;
	}
	public double add(int ticket,boolean premium,double discount) {
		System.out.println("3 parameter method");
		if(premium==true) {
			totalamt=ticket*350;
			return totalamt-discount;
		}
		totalamt=ticket*200;
		return totalamt-discount;
	}
	public static void main(String[] args) {
		MovieTicket mt=new MovieTicket();
		System.out.println(mt.add(4,true));
		System.out.println(mt.add(2, false,50.0));
	}

}
