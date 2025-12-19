package newlogical;

interface inter1{
	public static void main(String[] args) {
		
	}
	//public int m1(int n) ;
	default void me(){
		System.out.println("hello default");
	}
	
}

interface inter2{
	//public int m1(int n) ;
	default void me(){
		System.out.println("hello default77");
	}
}
public class DemoTest implements inter1 ,inter2{
	public static void main(String[] args) {
		
		DemoTest d=new DemoTest();
		d.me();
		
		
		
		
		
		
	}

	@Override
	public void me() {
		// TODO Auto-generated method stub
		inter2.super.me();
	}	
		
		
		
	}
		//inter1 t=(a,b)->System.out.println("Hello i am lemdas   "  +  (a+b)); 
//inter1 t=n->n;
		//t.m1(20,30);
		//t.m1(12,12);
		//System.out.println(t.m1(4));
		/*	Runnable r=()->{
		for (int i = 0; i < 100; i++) {
			System.out.println("hello i am chiled class");
		}
	};
	Thread t=new Thread(r);
	t.start();
	for (int i = 0; i < 10; i++) {
		System.out.println("parant thread");
		
}


ArrayList<Integer> l =new ArrayList<Integer>();
l.add(20);
l.add(48);
System.out.println(l);

}
}
			
		
	}*/
