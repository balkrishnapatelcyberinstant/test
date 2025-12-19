package demo;

public class Scanner {
	public static void main(String args[]) {
		int a=10,b=1,c;
		try{
			if(b==1){
				throw new ArithmeticException("/by one");
			}
			else{
				c=a/b;
			System.out.println(c);
			}
		}
		catch(ArithmeticException e){
			System.out.println(e);
			
		}
		
		finally{
		System.out.println("bye");}
	}

	public String nextLine() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
