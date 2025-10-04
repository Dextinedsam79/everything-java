import java.util.Scanner;

class Alpha2 implements Runnable{
	
	public void run() {
		banking();
	}
	public void banking() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Please enter yout acount number: ");
		int acctNum = scan.nextInt();
		System.out.println("Please enter yout acount pin: ");
		int cardPin = scan.nextInt();
		System.out.println("Collect your cash");
}
}

class Beta implements  Runnable{
	public void run() {
		importantMsg();
	}
	public void importantMsg() {
		for(int i =0; i<4; i++) {
			System.out.println("Focus is the key to master any skill");
			try {
				Thread.sleep(4000);
			}
			catch(Exception e) {
				System.out.println("Some Problem");
			}
		}
	}
}

class Gamma implements Runnable{
	public void run() {
		printStr();
	}
	public void printStr() {
		for(int i =0; i<4; i++) {
			System.out.println("*****");
			try {
				Thread.sleep(4000);
			}
			catch(Exception e) {
				System.out.println("Some Problem");
			}
		}
	
}
}


public class LaunchMultiThread {

	public static void main(String[] args) {
Alpha2 a =new Alpha2();
Beta b = new Beta();
Gamma g = new Gamma();
Thread t1 = new Thread(a);
Thread t2 = new Thread(b);
Thread t3 = new Thread(g);

t1.start();
t2.start();
t3.start();
	
	}

}


/*import java.util.Scanner;

class Alpha2 extends Thread{
	
	public void run() {
		banking();
	}
	public void banking() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Please enter yout acount number: ");
		int acctNum = scan.nextInt();
		System.out.println("Please enter yout acount pin: ");
		int cardPin = scan.nextInt();
		System.out.println("Collect your cash");
}
}

class Beta extends Thread{
	public void run() {
		importantMsg();
	}
	public void importantMsg() {
		for(int i =0; i<4; i++) {
			System.out.println("Focus is the key to master any skill");
			try {
				Thread.sleep(4000);
			}
			catch(Exception e) {
				System.out.println("Some Problem");
			}
		}
	}
}

class Gamma extends Thread{
	public void run() {
		printStr();
	}
	public void printStr() {
		for(int i =0; i<4; i++) {
			System.out.println("*****");
			try {
				Thread.sleep(4000);
			}
			catch(Exception e) {
				System.out.println("Some Problem");
			}
		}
	
}
}


public class LaunchMultiThread {

	public static void main(String[] args) {
Alpha2 a =new Alpha2();
Beta b = new Beta();
Gamma g = new Gamma();

a.start();
b.start();
g.start();
	
	}

}
*/