package Synchronization;

public class Bankaccount {
	int bal=1000;
		synchronized public void withdraw(int amt) {
			if(bal>amt) {
				System.out.println(Thread.currentThread().getName()+": withdraw proccessing");
				bal-=amt;
				System.out.println(Thread.currentThread().getName()+": withdraw succssfully");
				System.out.println(Thread.currentThread().getName()+":remaining bal :"+bal);
			}else {
				System.out.println(Thread.currentThread().getName()+":+Insufficient balance");
			}
		}


	

		public static void main(String[] args) throws InterruptedException {
		
			Bankaccount b1=new Bankaccount();
			Thread t1=new Thread(() ->b1.withdraw(900));
			Thread t2=new Thread(()->b1.withdraw(900));
			
			t1.start();
			//t1.join();
			t2.start();

		}

	}

