package multitreading;

class Display {
	public static synchronized void wish(String name) {
		for (int i = 0; i < 5; i++) {
			System.out.print("good morning:");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			}
			System.out.println(name);
		}
	}
}

class MyThread5 extends Thread {
	Display d;
	String name;

	MyThread5(Display d, String name) {
		this.d = d;
		this.name = name;
	}

	public void run() {
		d.wish(name);
	}
}

class SynchronizeDemo {
	public static void main(String[] args) {
		Display d1 = new Display();
		Display d2 = new Display();
		MyThread5 t1 = new MyThread5(d1, "dhoni");
		MyThread5 t2 = new MyThread5(d2, "yuvaraj");
		t1.start();
		t2.start();
	}
}