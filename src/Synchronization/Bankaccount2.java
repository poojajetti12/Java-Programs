package Synchronization;

public class Bankaccount2 extends Thread{
	int bal=1000;
	synchronized void withDraw(int amt) throws InterruptedException {
		while(bal<amt) {
			System.out.println(Thread.currentThread().getName()+"insufficient balance");
			System.out.println(Thread.currentThread().getName()+"waiting state....");
			wait();
		}
		System.out.println(Thread.currentThread().getName()+"withdraw success");
		bal-=amt;
		System.out.println(Thread.currentThread().getName()+"remaining balance"+bal);
	}


public static void main(String[]args) {
	Bankaccount2 b1=new Bankaccount2();
	Thread t1=new Thread(()->{
		try {
			b1.withDraw(2000);
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
	});
	t1.start();
	System.out.println("exection completed");
}
}