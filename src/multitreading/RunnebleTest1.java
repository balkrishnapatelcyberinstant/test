package multitreading;

public class RunnebleTest1 implements Runnable {

	@Override
	public void run() {
		String name = null;
		for (int i = 0; i < 1; i++) {
			System.out.println("Run"  +i+""+name);
		}
		
	}
public static void main(String[] args) {
	System.out.println(Thread.currentThread().getName());
	RunnebleTest1 r= new RunnebleTest1();
	
	//RunnebleTest1 w= new RunnebleTest1();
	Thread t=new Thread(r);
	System.out.println(t.getName());//Thread-0
	Thread.currentThread().setName("Bhaskar Thread");
	System.out.println(Thread.currentThread().getName());
	//Thread t2=new Thread(w,"rahul");
	//r.run();
	t.start();
	//t.start();
	System.out.println(t.getName());
	for (int i = 0; i < 1; i++) {
		System.out.println("main"+i); 
		}
}
}









