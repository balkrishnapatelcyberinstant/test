package ExceptioN;

public class TestA1 {

	public static void main(String[] args) {
		try {
			System.out.println("Out try block executed");
			//System.out.println(10 / 0);
			try{
				System.out.println("In Hello");
			}
			catch(ArithmeticException e){
				//System.out.println(10/0);
			}
			finally{
				System.out.println("Finally1");
				//System.out.println(10/0);
			}
		} catch (ArithmeticException e) {
			System.out.println("catch block executed");	
		}
		
		finally {
			System.out.println("finally block executed");
			System.out.println("Finally @2");
			System.out.println(10/0);
		}
		//catch(ArithmeticException e){}
		
	}
}
