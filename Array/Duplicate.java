package Array;
import java.util.Arrays;
import java.lang.*;
import java.util.*;

public class Duplicate 
{
	static int[] arr= {2,5,7,5,1};
	
	public static void main(String[] args) 
	 {
		 System.out.println("Reverse arrays ");
		 rev();
		 System.out.println("Occurence arrays ");		 
		 occurence();
		 System.out.println("Sorted ");		 
		 System.out.println(sorted());
		 System.out.println("Duplicates arrays ");
		 duplicate();
		 System.out.println("Unique arrays ");
		 nodup();
		 System.out.println("Merged arrays ");
		 merge();
		 seclorge();
		 System.out.println("the give Arrays is Palindrome -"+palindrome());
		 counts();
		 
	}
	 
	 
	 
	 
	 static void avg()
	 {
		 int sum=0;
		 for(int i=0;i<arr.length;i++)
		 {
			sum=sum+arr[i];
		 }
		 double a=sum/arr.length;
		 System.out.println("average is "+a);
	 }
	 
	 
      static void rev()
      {
    	  int[] arr1=new int[arr.length];
    	  for(int i=0;i<arr.length;i++)
      {
    		arr1[i]=arr[arr.length-1-i] ;
      }
    	  
    	  System.out.println(Arrays.toString(arr1));
    	  
      }
      
      
      
      static void occurence()
      {
    	  int[] a= {1,5,1,6,1,8,8,5,5,5};
    	  int[] b=new int[10];
           for(int i=0;i<a.length;i++)
           {
        	  b[a[i]]++;
           }
           for (int j=0;j<b.length;j++)
           {
        	   if(b[j]>0)
        		   System.out.println( j+"-"+b[j]);
           }
           
       }
      
      
      
      static boolean sorted()
      {
    	 Arrays.sort(arr);
    	 for(int i=0;i<arr.length-1;i++)
    	 {
    		 if(arr[i]>arr[i+1])
    		 {
    			return false;
    		 }
    		 
    	 }
    	 return true;
      }
      
      static void duplicate()
      {
    	  int[] a= {1,5,1,6,1,8,8,5,5,5};
    	  int[] b=new int[10];
           for(int i=0;i<a.length;i++)
           {
       
        	  b[a[i]]++;
           }
           for (int j=0;j<b.length;j++)
           {
        	   if(b[j]>1)
        		   System.out.println( j+"-"+b[j]);
           }
           
       }
      
      static void nodup()
      {
    	  int[] ab= {1,5,1,6,1,8,5};
    	  int[] a=new int[10];
    	  for(int i=0;i<ab.length;i++)
    	  {
    		  
    		  a[ab[i]]++;
    	  }
    	  for(int j=0;j<a.length;j++)
    	  {
    		  if(a[j]==1)
    		  System.out.println(j+"-"+a[j]);
    	  }
      }
      
     static void merge()
     {
    	 int[] a= {1,2,3};
    	 int[] b= {4,5,6};
    	 int[] merge = new int[a.length+b.length];
    	 for(int i=0;i<a.length;i++)
    	 {
    		 merge[i]=a[i];
    	 }
    	 for(int j=0;j<b.length;j++)
    	 {
    		 merge[a.length+j]=b[j];
    	 }
    	 System.out.println(Arrays.toString(merge));
     }
     
     static void seclorge()
     {
    	 Arrays.sort(arr);
    	 System.out.println("secound smalest element "+ arr[1]);
    	 System.out.println("secound largest element "+ arr[arr.length-2]);
     }
     
     static boolean palindrome()
     {
    	 int[] a= {1,2,3,2,1};
    	 int i=0,j=a.length-1;
    	 while(i<j)
    	 {
    		 if(a[i]!=a[j])
    		 {
    			 return false;
    		 }
    		 i++;
    		 j--;
    	 }
    	 return true;
     }
     
     static void counts()
     {
    	 int[] a= {1,2,3,4,5,6,7,8,9,10,11,12};
    	 int c=0,c1=0;
    	 for(int i=0;i<a.length;i++)
    	 {
    		 if(a[i]%2==0)
    			 c++;
    		 else
    			 c1++;
    	 }
    	 System.out.println("Even Arrays elements is - "+c);
    	 System.out.println("Odd Arrays elements is - "+c1);
     }
}
    	 

