abstract class Teat13{ 
    static int a=10;
	static void mi()
	{
		System.out.println("hello");
	}
	
}
class Test14 extends Teat13
{
public static void main(String args[])
{
	Teat13.mi();
	System.out.println(Teat13.a);
}
}