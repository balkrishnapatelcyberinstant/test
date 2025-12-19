package logical;
import java.util.*;
public class CountNoOfChar {
		public static void main(String[] args) {
			String str = "Krishna";
			    char toCheck= 'K';
			    int count = 0;

			    for (char c: str.toCharArray()) {
			  
			        if (c == toCheck) {
			            count++;
			        }
			    }
			    System.out.println(count);
				
			}
		}
		