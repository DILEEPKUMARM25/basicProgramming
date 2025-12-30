package Array;

public class frequancy {
	static String str =" JaVA is a programMinG LanguAge";

	public static void main(String[] args) 
	{


		uniq();
	}
	static void aa() 
	{
		
		int[] arr =new int[127];
		for(int i=0;i<str.length();i++)
		{
		arr[str.charAt(i)]++;	
		}
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]>0)
				System.out.println((char)j+" "+arr[j]);
		}
	}
	static void vowel()
	{
			int[] arr =new int[127];
			 str=str.replaceAll("[^aeiouAEIOU]","");
			 System.out.println(str);
		for(int i=0;i<str.length();i++)
		{
		arr[str.charAt(i)]++;	
		}
		for(int j=0;j<arr.length;j++)
		{ 
			if(arr[j]>0)
				System.out.println((char)j+" "+arr[j]);
		}
	}
	
	static void dup()
	{
			int[] arr =new int[127];
		for(int i=0;i<str.length();i++)
		{
		arr[str.charAt(i)]++;	
		}
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]>1)
				System.out.println((char)j+" "+arr[j]);
		}
	}
static void uniq()
{
	int[] arr =new int[127];
	for(int i=0;i<str.length();i++)
	{
	arr[str.charAt(i)]++;	
	}
	for(int j=0;j<arr.length;j++)
	{
		if(arr[j]==1)
			System.out.println((char)j+" "+arr[j]);	
}
}
}


