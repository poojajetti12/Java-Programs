package Threads;

 class Task3 {
	    int food =0;
	    synchronized void collectFood(String cusname)
	    {
	        System.out.println(cusname+" Check for food Availability");
	        while(food==0)
	        {
	            System.out.println(cusname+" Food is Unavailable.Waiting...");
	            try{
	                wait();
	            }
	            catch(InterruptedException ae)
	            {
	                Thread.currentThread().interrupt();
	                return;
	            }
	        }
	        System.out.println(cusname+" Food is now Avaiable");
	        food--;
	        System.out.println(cusname+" is collected the food");
	        System.out.println("Remaining food is"+food);
	    }
	    synchronized void addfood(int quantity)
	    {
	        System.out.println("Chef is preparing food");
	        try{
	            Thread.sleep(2000);
	        }catch(InterruptedException ae)
	        {
	            Thread.currentThread().interrupt();
	            return;
	        }
	        food+=quantity;
	        System.out.println("Chef added "+quantity+" food items to the counter");
	        System.out.println("Chef notifying to all the customers");
	        notifyAll();
	    }
	
	
	    public static void main(String [] args){
	        Task3 fc = new Task3();
	        Thread c1= new Thread(()->{
	            fc.collectFood("ram");
	        });
	        Thread c2 = new Thread(()->{
	            fc.collectFood("Tharun");
	        });
	        Thread c3 = new Thread(()->{
	            fc.collectFood("dhruva");
	        });
	        Thread chef= new Thread(()->{
	            fc.addfood(3);
	        });
	        c1.start();
	        c2.start();
	        c3.start();
	        chef.start();
	    }
	}

