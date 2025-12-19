package newlogical;

public class SwappingValue {
public static void main(String[] args) {
	int a=20;
	int b=30;
	b=a+b;
	a=b-a;
	b=b-a;
	System.out.println(a);
	System.out.println(b);
}
}
