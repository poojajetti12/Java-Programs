package Methods;
import java.util.Random;
import java.util.Scanner;
public class RPS {
	static int cs;
	static int us;
	static int tie;
	static Scanner s=new Scanner(System.in);

	public static void gameStart() {
		
		Random rd=new Random();
		String arr[]= {"R","P","S"};
		System.out.println("enter the user input:");
		int usi=s.nextInt();
		if(usi<0||usi>2) {
			System.out.println("invaild user input:");
			return;
		}
		String usc=arr[usi];
		System.out.println("user input:"+usc);
		
		int cmi=rd.nextInt(3);
		String cmc=arr[cmi];
		System.out.println("computer choice:"+cmi);
		
		if(usc.equals(cmc)) {
			System.out.println("game is tie:");
			tie++;
		}
		else if(usc.equals("S")&&cmc.equals("P")||usc.equals("R")&&cmc.equals("S")||usc.equals("P")&&cmc.equals("R")) {
			System.out.println("user win");
			us++;
		}else
		{
			System.out.println("computer win");
			cs++;
		}

	}
	public static void score() {
		System.out.println("Computer score:"+cs);
		System.out.println("user score:"+us);
		System.out.println("tie:"+tie);
	}
	public static void main(String[] args) {
		
		boolean starts=true;
		while(true) {
		System.out.println("1.start game\n 2.check score\n 3.exit" );
		System.out.println("enter choice");
		int choice=s.nextInt();
		
		switch(choice) {
		case 1:gameStart();
		break;
		case 2:score();
		break;
		case 3:
			System.out.println("come again and play:");
			starts=false;
			return;
			
		default:
			System.out.println("invaild choice! please choose valid choice");
		
		
		
		}
	}
	}
}
