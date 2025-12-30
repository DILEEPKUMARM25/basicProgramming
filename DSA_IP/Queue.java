package DSA_IP;

public class Queue {
	int[] Queue;
	int toq;
	int boq;
	
	Queue(int size)
	{	
		Queue=new int [size];
		toq=-1;
		boq=-1;
	}
	 
	 public boolean isEmpty()
	 {
		 return  toq==-1|| boq==Queue.length;
	 }
	 
	 public boolean isFull()
	 {
		 return toq==Queue.length-1;
	 }
	 
	 void enQueue(int no)
	 {
		 if(isFull())
		 {
			System.out.println("Queue  is full "); 
		 }
		 else if(boq==-1) {
			 boq=0;
			 Queue[++toq]=no;
			 System.out.println(no+" - value insert");
		 }
		 else {
			 Queue[++toq]=no;
			 System.out.println(no+" - value insert");
		 }
	 }
	 
	 void deQueue()
	 {
		 if(isEmpty())
		 {
			System.out.println("Empty"); 
		 }
		 else {
			 int value=Queue[boq];
			 if(boq>toq)
				 boq=toq=-1;
				 System.out.println("the value is -"+value);
		 }
	 }
	 
	 
	 
public static void main(String[] args) {
	Queue s=new Queue(4);
	System.out.println("the Queue is empty : "+ s.isEmpty());
	System.out.println("the Queue isFull : "+ s.isFull());
	s.enQueue(20);
	s.enQueue(10);
	s.enQueue(5);
	s.enQueue(5);
	s.enQueue(51);
	
	
	
	
	
}

}
