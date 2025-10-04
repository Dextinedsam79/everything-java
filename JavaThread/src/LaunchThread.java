
public class LaunchThread extends Thread {
	
	public LaunchThread(String name) {
		super(name);
	}

	public static void main(String[] args) {
		System.out.println("Main Thread Sttarted");
		
		LaunchThread t1 = new LaunchThread("My Thread1");
		LaunchThread t2 = new LaunchThread("My Thread2");
		System.out.println(t1.isAlive());
		System.out.println(t2.isAlive());
		t1.start();
		t2.start();
		System.out.println(t1.isAlive());
		System.out.println(t2.isAlive());
		System.out.println("Main Thread completed");;

	}
	
	public void run() {
		System.out.println("Task for my new thread");
	}

}
