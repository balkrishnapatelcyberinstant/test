package logical;

public class Fibonaccie {
	public static void main(String args[]){
		int i=1,a=0,b=1,c,n=6;
		System.out.print(a+""+b );
		while(i<=n)
		{
			c=a+b;
			System.out.print(c);
			a=b;
			b=c;
			i++;
			
		}
		
		
	}

}
