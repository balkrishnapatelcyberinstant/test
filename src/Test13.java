
public class Test13 {
	public static void main(String args[]){
		String str1=new String("this is java prog"); 
		char ch;
		for (int i = 0; i < str1.length(); i++) {
			ch=str1.charAt(i);
			if(ch>=97 && ch<=122)
			{
				System.out.print((char)(ch-32));
			}
			else{
				System.out.print(ch);
			}
		}
		
	}
}