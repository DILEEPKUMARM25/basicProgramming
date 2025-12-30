package Array;

public class Arrays {
	public static void main(String[] args)
	{
		int [] a= {1,2,3,4};
		int i=0,j=a.length-1;
		while(i<j)
		{
		 int temp =a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;
		}
//		for(int k=0;k<a.length;k++)
//		{
//			System.out.print(a[k]+",");
//		}
System.out.println(java.util.Arrays.toString(a));
		
	}

}
