package CustomException;
public class Onlineshopping {
	static int availablestock=10;
	static int quantity=20;
	static void shopping() throws Outofstock{
		try {
		if(quantity>availablestock) {
			throw new Outofstock("requested quantity is not available");
		}
		System.out.println("order place is comfirm");	
		availablestock=availablestock-quantity;
		System.out.println("remaining stock:"+availablestock);
	}catch(Outofstock e) {
		System.out.println("Exception:"+e.getMessage());
		
	}
	}
	public static void main(String[]args) throws Outofstock{
		shopping();
	}
}
