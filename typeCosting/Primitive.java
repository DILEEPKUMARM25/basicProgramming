package typeCosting;

public class Primitive {
public static void main(String[] args)
{
	aaa();
	bbb();
	cc();
	dd();
	ee();
	ff();
}



static void aaa() 
{
	String a="hello";
	String res="";
	for(int i=0;i<a.length();i++)
	{
		char b=(char)(a.charAt(i)+4);
		res=res+b;
		
	}
	System.out.println(res);
}

static void bbb()
{
	String a="MeThODovERloAdlnG";
	String res="";
	for (int i=0;i<a.length();i++) 
	{
	int b=a.charAt(i);
	if(b>=65 && b<=90)
	{
		char e=(char)(a.charAt(i)+32);
		res=res+e;
	}
	else 
	{
		char d=(char)(a.charAt(i)-32);
		res=res+d;
	}
	}
	System.out.println(res);
	}

static void cc()
{
	String a="adikz";
	String res="";
	for(int i=0;i<a.length()-1;i++)
	{
		char x=a.charAt(i);
		if(x=='z')
		{
			x='A';
		
			res=res+x;
		}
		else
		{
		char b=(char)(a.charAt(i)+1);
		res=res+b;
		}
		
	}
	System.out.println(res);
}

static void dd()
{
	String a="adikz";
	String res="";
	for(int i=0;i<a.length();i++)
	{
		char x=a.charAt(i);
		if(x=='z')
		{
			x='A';
			res=x+res;
		}
		else
		{
		char b=(char)(a.charAt(i)+1);
		res=b+res;
		}
		
	}
	
	System.out.println(res);
}

static void ee()
{
	String a="AaBbZzk";
	String res="";
	for (int i=0;i<a.length();i++) 
	{
		char y=a.charAt(i);
	int b=a.charAt(i);
	if(b>=65 && b<=89)
	{
		char e=(char)(a.charAt(i)+1);
		res=res+e;
	}
	else if(y=='Z')
	{
	y='a';
	res=res+y;
	}
	else if(y=='z')
	{
	y='A';
	res=res+y;
	}
	else 
	{
		char d=(char)(a.charAt(i)+1);
		res=res+d;
	}
	}
	System.out.println(res);
	}																				

static void ff()
{
	String c="methodoverloadingu";
	String res="";
	for(int i=0;i<c.length();i++)
	{
		char a =c.charAt(i);
		if(a=='a'||a=='e'|| a=='i'|| a=='o'|| a=='u')
		{
		char b=(char)(c.charAt(i)-32);
		res=res+b;
		}
		else {
			char b=(char)(c.charAt(i));
			res=res+b;	
		}
		
	}
	System.out.println(res);
}	
}

