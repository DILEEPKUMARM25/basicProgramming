package Number;

public class Strong {
	public static void main( String[] args)
	{
	int no=145;
	int sum=0;
	int copy=no;
	while(no!=0)
	{
		int rem=no%10;
		sum=sum+fact(rem);
		no=no/10;
		
	}
	if(copy==sum)
		System.out.println("Strong no");
	else 
		
		System.out.println("not a Strong no");
		
	}
	static int fact(int no)
	{
		int mul=1;
		for(int i=no;i>1;i--)
		{
			mul=mul*i;
		}
		return mul;
	}
	

}
