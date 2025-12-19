package demo;

public class MyRannableA implements Runnable {

	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("chaild");	
		}
	}
}
class ThreadDemo{
	public static void main (String []args) {
		MyRannableA r=new MyRannableA();
		Thread t=new Thread(r);
		t.start();
		for (int i = 0; i <10; i++) {
			System.out.println("main thread");			
		}
		
	}
} 