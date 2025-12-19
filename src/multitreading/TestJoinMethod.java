package multitreading;

public class TestJoinMethod extends Thread{  
	  public void run(){  
		   System.out.println("running...");  
		  }  
		 public static void main(String args[]){  
		  TestJoinMethod t1=new TestJoinMethod();  
		  TestJoinMethod t2=new TestJoinMethod();  
		  System.out.println("Name of t1:"+t1.getName());  
		  System.out.println("Name of t2:"+t2.getName());  
		  System.out.println("id of t1:"+t1.getId());  
		  
		  t1.start();  
		  t2.start();  
		  System.out.println("Name of t3:"+t2.getName());  
		  t1.setName("Sonoo Jaiswal");  
		  System.out.println("After changing name of t1:"+t1.getName());  
		 }  
		}


