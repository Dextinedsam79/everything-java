
 class Alpha implements Runnable{

	@Override
	public void run() {
System.out.println("Task of the Thread");		
	}
	
}
public class MyJavaThread {
	

	public static void main(String[] args) {
		int a = 1;
		int b = 2;
		for(int i =0; i<=b; i++) {
			System.out.println("Focus is important to learn any skill");
		}
		disp();
		System.out.println("Telusko Learning App logged out");
		
		new Thread(()->{
			System.out.println("Task for the new Thread");
		}).start();

	}
	
	static void disp() {
		System.out.println("New DevOps course launched last week");
	}

}
