package ControlFlow;
import java.util.Scanner;
public class Switchpractice {

		public static void main(String[] args) {
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter a character:");
//			char ch = sc.next().charAt(0);
//			switch(ch){
//			case 'a':
//				System.out.println("character is a vowel");
//				break;
//			case 'e':
//				System.out.println("character is a vowel");
//				break;
//			case 'o' :
//				System.out.println("character is a vowel");
//				break;
//			case 'u' :
//				System.out.println("character is a vowel");
//				break;
//			default:
//				System.out.println("the character is a consonant");
//				break;
//				
//					}

	// calculator using +,-,*,%,and /
			Scanner sc = new Scanner(System.in);
			System.out.println("enter the value a:");
			int a = sc.nextInt();
			System.out.println("enter the value b:");
			int b = sc.nextInt();
			System.out.println("enter the operator:");
			char ch = sc.next().charAt(0);
			switch(ch){
			case '+':
				System.out.println("Add is :"+(a+b));
				break;
			case '-':
				System.out.println("Sub is:"+(a-b));
				break;
			case '*':
				System.out.println("Mutli is:"+(a*b));
				break;
			case '%':
				System.out.println("Mod is:"+(a%b));
				break;
			case '/':
				System.out.println("Div is:"+(a/b));
				break;
			default:
				System.out.println("Invaild operator");
				break;
			}
			}
		}

