package com.Amazon.www;

public class Sample1 {
	static String a="programming";
	static String b="p12rog6924rammi421g";
	static String c= "java is programming language";
	static String d =" java    nhdb   ajgvdsn k";
	 public static void main(String[] args)
	{
	rev();
	System.out.println(a.replaceAll("[aeiou]",""));
	System.out.println(a.replaceAll("[^aeiou]",""));
	oddeven();
	System.out.println(b.replaceAll("[^0-9]",""));
	System.out.println(c.replaceAll(" ","#"));
	System.out.println(d.replaceAll(" +"," "));
	System.out.println(a.replaceAll("[aeiou]","#"));
	count();
	}

	public static void rev()
	{
	 int i=0, e=a.length()-1;
	 int mid = (i+e)/2;
	 System.out.println(a.substring(1));


	 System.out.println(a.substring(0,e));
	String m=a.substring(0,mid);
	String n=a.substring(mid+1);
	 System.out.println(m+n);
	}
	 public static void oddeven()
	{
	String res="";
	String res1="";
	 for(int i=0;i<a.length();i++)
	{
	if(i%2==0)
	{
	res=res+a.charAt(i);
	}
	else
	{
	res1=res1+a.charAt(i);
	}
	}
	System.out.println(res);
	System.out.println(res1);
	}
	public static void count()
	{
	int count=0;
	 for(int i=0;i<a.length();i++)
	{
	char ch = a.charAt(i);
	if(ch=='m')
	{
	count++;
	}
	}
	System.out.println(count);
	}
	}


