package ExceptioN;

class Parent {
 public void Parent( int i){
 System.out.println(i);
 }
 
 }
 class TestA2 extends Parent{ 
	 public void Parent(float f){
		 System.out.println(f);
		 }
 public static void main(String[] args){
	 TestA2 c=new TestA2();
	c.Parent(7);
	 
 }
 
 }
 