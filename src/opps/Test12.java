package opps;
class AB{
	int a;
	String name;
	public void animal() {
		System.out.println("Animal");
		
	}
	AB(){
		System.out.println("AB cons");
	}
}
class BA extends AB{
	float f;
	public BA(int a,String name,float f){
		super();
		
		super.a=a;
		super.animal();
		this.f=f;
		this.name=name;
		
	}
	
	public void mb1(){
		System.out.println(a+" "+f+" "+name);
	}
}
public class Test12 {
	public static void main(String args[]){
		BA ba=new BA(1, "Rahul", 10000f);
		ba.mb1();
	}

}
