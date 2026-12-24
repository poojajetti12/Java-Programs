package Methods;
public class Onlinefood {
	int oid;
	String cname;
	String rname;
	String food_item;
	int quantity;
	int price_per_item;
	double bill;
	double discount;
	double deliverycharge;
	//parameterized constructor
	public Onlinefood(int oid,String cname,String rname,String food_item,int quantity,int price_per_item) {
		this.oid=oid;
		this.cname=cname;
		this.rname=rname;
		this.food_item=food_item;
		this.quantity=quantity;
		this.price_per_item=price_per_item;
		
	}
	public double totalbill() {
		bill=quantity*price_per_item;
		return bill;
	}
	public  double discount() {
		if(bill>1000) {
	      discount=(bill*15)/100;	
		}else {
			discount=0;
		}
			return discount;
	}
	public double deliverycharge() {
		
		if(bill<500) {
			deliverycharge=50;
		}
		return deliverycharge;
		
	}
		public void display() {
			System.out.println("oid:"+oid);
			System.out.println("cname:"+cname);
			System.out.println("rname:"+rname);
			System.out.println("food_item:"+food_item);
			System.out.println("quantity:"+quantity);
			System.out.println("price_per_item:"+price_per_item);
			System.out.println();
			System.out.println(totalbill());
			System.out.println(discount());
			System.out.println(deliverycharge());
		}

	public static void main(String[] args) {
		Onlinefood of1=new Onlinefood(101,"ram","ABC","dosa",10,45);
		Onlinefood of2=new Onlinefood(102,"sam","XYZ","rice",20,80);
		Onlinefood of3=new Onlinefood(103,"ram","QWE","puri",30,70);
		
        of1.display();
        of2.display();
        of3.display();
	
		

	}

}
