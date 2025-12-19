package multitreading;
class A{}
public final class Test1 extends A {
	int  m1(){
		System.out.println("hello");
		return 0;}
	
	public static void main(String [] args){
		Test1 t = new Test1();
		t.m1();
System.out.println("hello");
}
	}


