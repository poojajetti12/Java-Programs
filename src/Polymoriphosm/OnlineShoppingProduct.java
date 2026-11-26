package Polymoriphosm;
public class OnlineShoppingProduct {
	String name;
	int price;
	String category;
	public  OnlineShoppingProduct(String name) {
		this.name=name;
	}
    public OnlineShoppingProduct(String name,int price) {
    	this.name=name;
    	this.price=price;
    }
    public OnlineShoppingProduct(String name,int price,String category) {
    	this.name=name;
    	this.price=price;
    	this.category=category;
    }
    public void display() {
    	System.out.println(" name:"+name);
    	System.out.println(" price:"+price);
    	System.out.println(" category:"+category);
    	System.out.println("............");
    }
	public static void main(String[] args) {
		OnlineShoppingProduct o1=new OnlineShoppingProduct("laptop");
		OnlineShoppingProduct o2=new OnlineShoppingProduct("phone",5000);
		OnlineShoppingProduct o3=new OnlineShoppingProduct("buds",1000,"electronics");
		
		o1.display();
		o2.display();
		o3.display();
	}

}
