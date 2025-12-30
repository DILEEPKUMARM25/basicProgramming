package DSA_IP;

public class stack {
	int[] stack;
	int topIndex;
	
	stack(int size)
	{
		stack=new int[size];
		topIndex=-1;
	}
	
	 public boolean isEmpty()
	 {
		 return  topIndex==-1;
	 }
	 
	 public boolean isFull()
	 {
		 return topIndex==stack.length-1;
	 }
	 
	 void push(int no)
	 {
		 if(isFull())
		 {
			System.out.println("stack  is full "); 
		 }
		 else {
			 stack[++topIndex]=no;
			 System.out.println(no+" - value insert");
		 }
	 }
	 
public static void main(String[] args) {
	stack s=new stack(4);
	System.out.println("the stack is empty : "+ s.isEmpty());
	System.out.println("the stack isFull : "+ s.isFull());
}
}
