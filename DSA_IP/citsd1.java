package DSA_IP;

import java.util.Arrays;

public class citsd1 {
		static String [] arr;
		
		public static void main(String[] args) {
			create(6);
			insert(2,"5");
			insert(3,"0");
			insert(5,"-2");
			searchByIndex(3);
			searchByIndex(1);
			searchByValue("0");
			searchByValue("5");
			deleteByValue("-2");
			deleteByIndex(2);
		}
		
		
	 static void create(int size)
	 {
		
				arr=new String[size] ;
			for(int i=0;i<size;i++)
			{
				arr[i]=null;
			}
			System.out.println(Arrays.toString(arr));
	}
	 
	 static void insert(int index,String num)
	 {
		if(arr[index]==null) 
		{
			arr[index]=num;
			System.out.println("insert complete");
		}
		else {
			System.out.println("already fill");
		}
		System.out.println(Arrays.toString(arr));
	 }
	 
	 static void travels()
	 {
		 for(int i=0;i<arr.length;i++)
		 {
			 System.out.println(arr[i]);
		 }
	 }
	 
	 static void searchByIndex(int index)
	 
	 {
		System.out.println(arr[index]);
		if(arr[index]!=null)
		{
			System.out.println("value is " +arr[index]);
		}
		else
		{
			System.out.println("index is empty");
		}
	 }
	 
	 static void searchByValue(String Val)
	 {
		 for(int i=0;i<arr.length;i++)
		 {
			 if(arr[i]==Val)
			 {
				 System.out.println("value present in index "+i);
			 return;
			 
			 }
		 }
		 System.out.println("value not present");
	 }
	 
	 static void deleteByIndex(int index)
	 {
		 if(arr[index]==null)
		 {
			 System.out.println("data not present");
		 }
		 else 
			 arr[index]=null;
		 System.out.println(Arrays.toString(arr));
	 }
	 
	 static void deleteByValue(String Val)
	 {
		 for(int i=0;i<arr.length;i++)
		 {
			 if(arr[i]==Val)
			 {
				 arr[i]=null;
			 return;
			 }
		 }
		 System.out.println("value not present");
		 System.out.println(Arrays.toString(arr));
	 }
	}


