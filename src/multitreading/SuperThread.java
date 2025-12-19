package multitreading;

public class SuperThread extends Thread{
		public void start(){
		super.start();
		System.out.println("Start Thread");
	}
	public void run(){
		System.out.println("Run Thread");
	}
	public static void main(String args[]){
		SuperThread t=new SuperThread();
		t.start();
		System.out.println("main Thread");
	}

}
