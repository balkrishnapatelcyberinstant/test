package opps;

public class Outer {
	public void m1() {
		System.out.println("hello");
		class A{
			public void sum(int i,int j) {
				System.out.println("sum ="+(i+j));
			}
		}
				A a=new A();
				a.sum(20, 30);
				a.sum(200, 300);
		
		
	}
	public static void main(String[] args) {
		new Outer().m1();
	}
}