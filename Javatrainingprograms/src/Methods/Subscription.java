package Methods;

public class Subscription {
	int user_id;
	String name;
	String platname;
	String splan;
	int price;
	int months;
	double discount;
	double Gst;
	//method1
	public Subscription(int user_id,String name,String platname,String splan,int price,int months) {
		this.user_id=user_id;
		this.name=name;
		this.platname=platname;
		this.splan=splan;
		this.price=price;
		this.months=months;
	}
	//method2
	public Subscription() {
		if(months%12==0) {
			discount=20;
		}
	}
	//method3
	public double Gst() {
		Gst=Gst+discount;
		return Gst;
	}
	//method4
	public void display() {
		System.out.println("user_id:"+user_id);
		System.out.println("name:"+name);
		System.out.println("platname:"+platname);
		System.out.println("splan:"+splan);
		System.out.println("price:"+price);
		System.out.println("months:"+months);
		System.out.println(Gst());
		System.out.println();
	}

	public static void main(String[] args) {
		Subscription s1=new Subscription(101,"pooja","hotstar","mobile plan",500,6);
		Subscription s2=new Subscription(102,"ram","prime","super plan",599,3);
		Subscription s3=new Subscription(103,"sam","netflex","basic plan",600,8);
		
		s1.display();
		s2.display();
		s3.display();
	}

}
