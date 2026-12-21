package Multthreadings;

public  class MultithreadDemo extends Thread{
	        public void run() {
		    for(int i=0;i<5;i++) {
			System.out.println(Thread.currentThread().getName()+""+i);
			try {
				if(i==2) {
				Thread.sleep(1000);
				}
			}catch(InterruptedException e) {
				//e.printStackTrace();
				System.out.println("it get exception,but not completing sleeping time");
			}
		}
		
	}
	        

	   public static void main(String[]args) throws InterruptedException {
		MultithreadDemo t1=new MultithreadDemo();
		t1.setName("ram");
		
		MultithreadDemo t2=new MultithreadDemo();
     	t2.setName("sam");
		
		//t1.setPriority(100);//illegalargumentexception
		t1.setPriority(10);//giving the just hint 
		t2.setPriority(9);
	
		
		System.out.println(t1.getName()+": "+t1.getPriority());
		 System.out.println(t2.getName()+":"+t2.getPriority());
		 
		 t1.start();
		 t1.join();
		// t1.interrupt();
		 t2.start();
		 
		
	}
}

