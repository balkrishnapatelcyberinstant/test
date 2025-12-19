package newlogical;

public class pattern2 {
	public static void main(String[] args) {
		int i,j;
		for ( i = 1; i <5; i++) {
			for ( j = 1; j <5; j++) {
				if(i==j)
					System.out.print("*");
				
				else 
					System.out.print("0");}
				
				j--;
				System.out.print("8");
				while(j>=1){
					if(i==j)
						System.out.print("$");
					else
						System.out.print("#");
					j--;
				}
				System.out.println();
				}
			
		}
	

}
