public abstract class Test22  
{  
    static int i = 102;  
    static void TestMethod()  
    {  
        System.out.println("hi !! I am good !!");  
    }  
}  
class TestClass extends Test22   
{  
    public static void main (String args[])  
    {  
        Test22.TestMethod();  
        System.out.println("i = "+Test22.i);  
    }  
}  