package Polymoriphosm;

public class ElectricityBill {
	int units;
	double servicecharge;
	double tax;
	
	public void CalculateBill(int units) {
		double bill=units*8;
		System.out.println("total bill:"+bill);
	}
	
	public void CalculateBill(int units,double servicecharge) {
		double bill=units*8;
		double total=bill+servicecharge;
		System.out.println("bill with servicecharge:"+total);
	}
	
	public void CalculateBill(int units,double servicecharge,double tax) {
		double bill=units*8;
		double total=bill+servicecharge;
		double finalbill=total+(total*tax/100);
		System.out.println("final bill:"+finalbill);
	}
	
	public static void main(String[] args) {
		 ElectricityBill eb= new ElectricityBill();
		 eb.CalculateBill(100);
		 eb.CalculateBill(100,50.0);
		 eb.CalculateBill(100,50.0,10.0);

	}

}
