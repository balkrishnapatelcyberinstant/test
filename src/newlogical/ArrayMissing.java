package newlogical;

public class ArrayMissing {
	public static void main(String[] args) {
		int arr[]={1,2,3,4,6,7};
		int a;
		a=7;
		int b= a*((a+1)/2);
		int c=0;
		for (int i:arr) {
			c+=i;
			
		}
		System.out.println(b-c);
	}

}
