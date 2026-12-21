package CustomException;

public class ATMCard {
	static int expiryear=2025;
	static void checkcard(int expireyear) throws CardExpire{
		if(expireyear<2026) {
			throw new CardExpire("ATM card is not expied");
		}
		else {
			System.out.println("ATM card is valid");
			System.out.println("transaction successful");
		}
	}
	public static void main(String[]args) {
		try {
			checkcard(expiryear);
		}
		catch(CardExpire e){
			System.out.println(e.getMessage());
			
		}
	}

}
