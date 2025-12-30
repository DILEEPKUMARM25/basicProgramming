package DSA_IP.Task;


class Nod{
	contact contact;
	Nod nod;
}
class contact{
	private String name;
	private String phno;
	
	contact(String name,String phno){
		this.name=name;
		this.phno=phno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhno() {
		return phno;
	}

	public void setPhno(String phno) {
		this.phno = phno;
	}
	
	
}

 class Task1 {

	Nod tail,head;
	int size;
	
	void createdNode(contact c) {
		head=new Nod();
		Nod node =new Nod();
		node.contact = c;
		node.nod = null;
		head = tail = node;
	}  
	
	void insert(int loc ,contact c) {
		Nod node=new Nod();
		node.contact=c;
		if(head==null)
		{
			 createdNode(c);
		}
		else if (loc == 0) {
			node.nod = head;
			head = node;
		}
		else {
			node.nod = null;
			tail.nod = node;
			tail = node;
		}
	}
	
	public void forwardTraverse() {
		
		Nod temp = head;
		while (temp != null) {
			System.out.println(temp.contact.getName() + "-"+temp.contact.getPhno());
			temp = temp.nod;
		}
		System.out.println();
	}
	
	
	
}


class Task{
	public static void main(String[] args) {
		Task1 t=new Task1();
		t.createdNode(new contact("Beerling", "975848240"));
		t.insert(1, new contact("Sushanth", "9875824582"));
		t.insert(1, new contact("Girish", "88482428488"));
		t.forwardTraverse();
	}
}

