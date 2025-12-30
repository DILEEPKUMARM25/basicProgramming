package String;

public class Emp {
	int no;
	String a;
	Emp(String a,int no)
	{
		this.no=no;
		this.a=a;
		
		}
	
	public static void main (String[] args)
	{
		Emp e=new Emp("aa",20);
		System.out.println(e.toString());
		System.out.println(e);
	}
	 public String toString()
	{
		return no+" "+a;
	}

}
