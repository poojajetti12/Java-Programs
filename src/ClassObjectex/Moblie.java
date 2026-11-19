package ClassObjectex;

public class Moblie {
	static String brand="Samsung";
	String model;
	int price;
	String color;
	//static block
	static {
		System.out.println("Moblie store opened");
	}
	//instance block
	{
		System.out.println("Moblie object created");
	}
	
	public static void main(String[] args) {
		Moblie m1 = new Moblie();
		m1.model="Galaxy A55";
		m1.price=35000;
		m1.color="Blue";
		
		System.out.println("\nbrand:"+brand);
		System.out.println("model:"+m1.model);
		System.out.println("price:"+m1.price);
		System.out.println("color:"+m1.color);
		
		Moblie m2 = new Moblie();
		m2.model="Galaxy S24";
		m2.price=75000;
		m2.color="Black";
		
		System.out.println("\nbrand:"+brand);
		System.out.println("model:"+m2.model);
		System.out.println("price:"+m2.price);
		System.out.println("color:"+m2.color);
		
	}

}
