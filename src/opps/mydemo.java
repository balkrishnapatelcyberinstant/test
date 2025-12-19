package opps;

public class mydemo{
	
	
	class ragv{
		public void methodone(){
			System.out.println("hello Krishna");
		}
	}
	public void outer() {
		ragv b=new ragv();
		b.methodone();
		
	}
	public static void main(String[] args) {
		System.out.println("helo PatelShab");
		mydemo a=new mydemo();
		a.outer();
	}
}