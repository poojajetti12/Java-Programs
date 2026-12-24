package Constructorchaining;
public class FoodDelivery {
	int oid;
	String restaurant;
	String fooditem;
	String location;
	public FoodDelivery() {
		this(1001,"paradise","chicken_biryani","hyd");	
	}

	public FoodDelivery(int oid,String restaurant,String fooditem,String location) {
		this.oid=oid;
		this.restaurant=restaurant;
		this.fooditem=fooditem;
		this.location=location;
	}
	public void display() {
		System.out.println("food order stared:");
		System.out.println("oid:"+oid);
		System.out.println("restaurant:"+restaurant);
		System.out.println("fooditem:"+fooditem);
		System.out.println("location:"+location);	
	}
	
	public static void main(String[] args) {
		FoodDelivery fd= new FoodDelivery();
		fd.display();
	}

}
