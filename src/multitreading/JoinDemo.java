package multitreading;

class MyThread2 extends Thread{
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("Hello Run");
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){}
		}
	}
}
public class JoinDemo {
	public static void main(String[] args) throws InterruptedException {
	MyThread2 t=new MyThread2();
	t.start();
	//t.join();

	t.yield();
	for (int i = 0; i < 10; i++) {
		System.out.println("main");
		
	}
	}

}
