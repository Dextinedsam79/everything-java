class Producer extends Thread{
Queue q;
int i = 1;

public Producer(Queue q) {
	this.q = q;
}

public void run() {
	while(true) {
		q.produce(i++);
	}
}

}

class Consumer extends Thread{
	Queue q;
	
  public  Consumer(Queue q) {
		this.q = q;
	}
	
	public void run() {
		while(true) {
		q.consume();
		}
	}
}

class Queue{
	int data;
	boolean flag = false;
	
	synchronized public void produce(int i) {
		try {
			if(flag == true) {
				System.out.println("Producer in wait state ");
				wait();
			}
			else {
				data = i;
				System.out.println("I have produced data "+ data);
				flag = true;
				notify();
			}
		}
		catch(Exception e) {
			
		}
	}
	
 synchronized public void consume() {
		try {
			if(flag ==false) {
				System.out.println("Consumer in wait state ");
				wait();
			}
			else {
				System.out.println("I have consumed the data "+ data);
				flag =false;
				notify();
			}
		}
		catch(Exception e) {
			
		}
	}
}
public class InterThread {

	public static void main(String[] args) {
		Queue queue = new Queue();
		Producer producer = new Producer(queue);
		Consumer consumer = new Consumer(queue);
		producer.start();
		consumer.start();

	}

}
