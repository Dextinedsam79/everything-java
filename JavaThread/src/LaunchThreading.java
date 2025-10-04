import java.util.Scanner;

class Alpha1{
	public void banking() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Please enter yout acount number: ");
		int acctNum = scan.nextInt();
		System.out.println("Please enter yout acount pin: ");
		int cardPin = scan.nextInt();
		System.out.println("Collect your cash");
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
public class LaunchThreading {

	public static void main(String[] args) {
		Alpha1 a = new Alpha1();
		a.banking();
		a.printStr();
		a.importantMsg();
		

	}

}
