package Number;

public class Num1 {
	
	   public static void main(String[] args)
	{
	long a=19387653248L;
	sum(a);
	mul(a);
	count(a);
	}
	static void sum(long a)
	{
	long sum=0L;
	long sum1=0L;
	while(a!=0)
	{
	long rem=a%10L;
	if(rem%2==0)
	sum=sum+rem;
	else
	sum1=sum1+rem;
	a=a/10;
	}
	System.out.println(sum);
	System.out.println(sum1);
	}

	static void mul(long a)
	{
	long sum=1L;
	long sum1=1L;
	while(a!=0)
	{
	long rem=a%10L;
	if(rem%2==0)
	sum=sum*rem;
	else
	sum1=sum1*rem;
	a=a/10;
	}
	System.out.println(sum);
	System.out.println(sum1);
	}

	static void count(long a)
	{
	long sum=0L;
	long sum1=0L;
	while(a!=0)
	{
	long rem=a%10L;
	if(rem%2==0)
	sum++;
	else
	sum1++;
	a=a/10;
	}
	System.out.println(sum);
	System.out.println(sum1);
	}
	

}
