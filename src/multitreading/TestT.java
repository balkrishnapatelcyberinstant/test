package multitreading;

public class TestT extends Thread {
	public void run(){
		for (int i = 0; i < 5; i++) {
			System.out.println("Run");
			try{
				Thread.sleep(2000);
			}
			catch(InterruptedException e){}
			
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		TestT t= new TestT();
		//t.join();
		t.start();
		t.join();
		for (int i = 0; i < 5; i++) {
			
		
		System.out.println("Main Thread");
	}}

}
