package multitreading;

public class ThreadDemo extends Thread {
	
	public void run(){
		System.out.println("Run");

	} 
	public static void main(String args[]){
		ThreadDemo t = new ThreadDemo();
		t.start();
		t.start();
	    t.run();
		System.out.println("Main method");
		t.start();
	}


}
