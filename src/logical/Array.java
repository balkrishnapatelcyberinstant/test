package logical;

public class Array {
		public static void main(String[] args) {
			int it[] = { 55, 40, 36, 66, 12, 18, 60 };
			int num = 6;
			for (int j = 0; j < it.length; j++) {
				if (it[j]%num == 0) {
					System.out.println(it[j]);   
					

				}
			}
		}
		
	}
