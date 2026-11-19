package ControlFlow;
import java.util.Scanner;
public class Switch2 {
		public static void main(String[] args) {
			
				Scanner Sc = new Scanner(System.in);
				
				System.out.println("Please enter the name:");
				String day = Sc.nextLine();
				
				day = day.toLowerCase();
				
				switch(day) {
				
				case "monday":
					System.out.println("day 1");
					break;
				case "tuesday":
					System.out.println("day 2");
					break;
				case "wednesday":
				System.out.println("day 3");
					break;
				case "thursday":
					System.out.println("day 4");
					break;
				case "friday":
					System.out.println("day 5");
					break;
				case "saturday":
					System.out.println("day 6");
					break;
				case "sunday":
					System.out.println("day 7");
				
				default:
				System.out.println("Invaild day");
				
				System.out.println("Program completed");	 
				}
				}

		}

