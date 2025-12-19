package newlogical;

public class SecondMin {
	public static void main(String[] args) {
		int arr[]={3,6,9,1,4,7,2,5,8};
		int fmin=arr[0];
		int smin=arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]<fmin){
				smin=fmin;
				fmin=arr[i];
			}
			else if(arr[i]<smin) {
				smin=arr[i];
				
			}
			
		}
		System.out.println("first minimum  "+fmin);
		System.out.println(smin);
	}

}
