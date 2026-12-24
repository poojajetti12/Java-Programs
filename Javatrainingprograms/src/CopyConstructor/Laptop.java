package CopyConstructor;

public class Laptop {
	String brand;
	String model;
	int price;
	public Laptop(String brand,String model,int price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	public void display() {
    System.out.println("brand :"+brand);
    System.out.println("model:"+model);
    System.out.println("price:"+price);
	}
    public Laptop(Laptop L) {
    	this.brand=L.brand;
    	this.model=L.model;
    	this.price=L.price;
    }
	public static void main(String[] args) {
		Laptop Laptop1=new Laptop("Dell","Inspiron 15",650);
	    Laptop Laptop2=new Laptop(Laptop1);
		System.out.print("Laptop1");
		Laptop1.display();
		System.out.print("Laptop2");
		Laptop2.display();
	}

}
