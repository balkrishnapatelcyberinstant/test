package multitreading;

public class ThreadB extends Thread {
	public void start()
	{
	System.out.println("no arg method");
	}
	public void run(int i)
	{
	System.out.println("int arg method");
	}
	

public static void main(String[] args)
{
ThreadB t=new ThreadB();
t.start();
t.run(1);
}
}