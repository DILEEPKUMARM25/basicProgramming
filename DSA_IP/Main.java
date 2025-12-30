package DSA_IP;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
	
	public static void main(String[] args) {
		Print p1=new Print();
		p1.added(new Document("Doc1",4));
		p1.added(new Document("Doc2",8));
		p1.added(new Document("Doc3",4));
		p1.Print();
	}
	

}

class Document{
	private String name;
	private int page;
	public Document(String name, int page) {
		this.name = name;
		this.page = page;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	
}

class Print{
	Queue<Document> que=new LinkedList<Document>();
	
	public 	void added(Document d1)
	{
		que.add(d1);
		System.out.println("file "+d1.getName()+" Added");
	}
	
	void Print() {
		while(!que.isEmpty())
		{
			Document d=que.poll();
			System.out.println("print "+d.getName()+ "is Process");
			try {
				Thread.sleep(d.getPage()*3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("file "+d.getName()+" completed");
		}
		System.out.println("All Completed");
	}
}
