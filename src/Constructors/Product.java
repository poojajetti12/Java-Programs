package Constructors;
public class Product {
	
		int pid;
		String name;
		double price;
		
		public Product() {
			this(102,"mobile",1000);
			System.out.println("default constructor");
		}
		
		public Product(int pid,String name,double price) {
			this.pid=pid;
			this.name=name;
			this.price=price;
		}
		public void display() {
			System.out.println(pid+" "+name+" "+price);
		}
		public Product(Product p) {
			this.pid=p.pid;
			this.name=p.name;
			this.price=p.price;
		}

		public static void main(String[] args) {
//			Product1 p1=new Product1(101,"laptop",30000);
//			Product1 p2=new Product1(p1);
//			
//			p1.display();
//			p2.display();
//
//		}
        Product p1=new Product();
        p1.display();
        Product p2=new Product(101,"laptop",45000);
	    p2.display();

	}
}


