package opps;
  class  Test39 {
	
	 int x=888;
	}
	class Child extends Test39
	{
	 int x=999;
	}
	class TestOverRiding
	{
	public static void main(String[] args)
	{Test39 p=new Test39();
	System.out.println(p.x);//888
	Child c=new Child();
	System.out.println(c.x);//999
	Test39 p1=new Child();
	System.out.println(p1.x);//888
	}
	}


