package in.javatechie;

public class EvenOddPrinterBy2Threads implements Runnable {
	
	static int count = 1;
	Object object; // to use the current object in the Synchronized block 
	

	public EvenOddPrinterBy2Threads(Object object) {
		super();
		this.object = object;
	}


	@Override
	public void run() {
		while(count <= 10) {
			if(count % 2 == 0 && Thread.currentThread().getName().equals("even")) {
				synchronized (object) {
					System.out.println("Thread name : "+Thread.currentThread().getName()+" value :"+count);
					count++;
					try {
						object.wait();
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			if(count % 2 != 0 && Thread.currentThread().getName().equals("odd")) {
				synchronized (object) {
					System.out.println("Thread name : "+Thread.currentThread().getName()+" value :"+count);
					count++;
					object.notify();
				}
			}
			
		}
		
	}
	
	public static void main(String[] args) {
        Object lock=new Object(); // to perform locking on the same object thats why it is defined in the constructor
        Runnable r1=new EvenOddPrinterBy2Threads(lock);
        Runnable r2=new EvenOddPrinterBy2Threads(lock);
        new Thread(r1, "even").start();
        new Thread(r2, "odd").start();
    }

}
