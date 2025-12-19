package opps;

public class TestOverLoading {

	
	public void m1(float f) {
		// TODO Auto-generated method stub
		System.out.println(f);
	}
		public void m1(int i, float f) {
		// TODO Auto-generated method stub
		
	}
	
	final void m1(int i) {
		// TODO Auto-generated method stub
		
	} 
	public static void main(String[] args) {
		TestOverLoading t = new TestOverLoading();
		t.m1(10.33f);
}
}
