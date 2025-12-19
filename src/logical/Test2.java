package logical;

public class Test2 {
	public static void main(String[] args) {
		int arr[]={6,4,8,2,5};
		int sum= 10;
		int temp=0;
		for (int i = 0; i < arr.length; i++) 
		{
				
			for (int j = temp; j < arr.length; j++) 
			{
				if((arr[i]+arr[j])==sum)
				{
				System.out.println(arr[i]+" "+arr[j]);
			    } 
			}
			temp++;
		}
	}
} 
