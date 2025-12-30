package Number;
import java.util.*;

public class Prime {
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	
	for(int j=2;j<=a;j++)
	{
		int no=j;
		boolean b=true;
		for(int i=2;i<=Math.sqrt(no);i++)
		{
			if(no%i==0)
			{
				b=false;
				break;
			}
		}
		if(b)
			System.out.println(no+"  prime");
	}
	
	}
}