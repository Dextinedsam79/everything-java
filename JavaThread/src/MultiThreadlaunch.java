import java.util.Scanner;

class Telusko implements Runnable
{
	public void run() 
	{
		Thread thread = new Thread().currentThread();
		String name = thread.getName();
		if(name.equals("Bank")) 
		{
			banking();			
		}
		else if(name.equals("FOCUS"))
		{
			importantMsg();
		}
		else 
		{
			printStr();
		}
	}
	
	public void banking() 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Please enter yout acount number: ");
		int acctNum = scan.nextInt();
		System.out.println("Please enter yout acount pin: ");
		int cardPin = scan.nextInt();
		System.out.println("Collect your cash");
}
	
	public void importantMsg()
	{
		for(int i =0; i<4; i++) 
		{
			System.out.println("Focus is the key to master any skill");
			try {
				Thread.sleep(4000);
			}
			catch(Exception e) 
			{
				System.out.println("Some Problem");
			}
		}
	}
	
	public void printStr() 
	{
		for(int i =0; i<4; i++) {
			System.out.println("*****");
			try 
			{
				Thread.sleep(4000);
			}
			catch(Exception e) 
			{
				System.out.println("Some Problem");
			}
		}
	
}
}
public class MultiThreadlaunch 
{

public static void main(String[] args) throws Exception
{
System.out.println("Main Thread App Started");	
Telusko telusko = new Telusko();
Thread t1 = new Thread(telusko);
Thread t2 = new  Thread(telusko);
Thread t3 = new Thread(telusko);
t1.setName("BANK");
t2.setName("FOCUS");
t3.setName("STAR");
t1.start();
t2.start();
t3.start();
t1.join();
t2.join();
t3.join();
System.out.println("Thread App Completed");
	}

}
