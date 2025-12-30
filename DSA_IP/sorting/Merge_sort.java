package DSA_IP.sorting;

import java.util.Arrays;

public class Merge_sort {
public static void main(String[] args) {
	int[] a= {3,1,8,6,7,4,2,5};
	int si=0,ei=a.length-1;
	mergeSort(a,si,ei);
	System.out.println(Arrays.toString(a));
}
public static void mergeSort(int[] a,int si,int ei)
{
	if(si<ei)
	{
		int mid=(si+ei)/2;
		mergeSort(a,si,mid);
		mergeSort(a,mid+1,ei);
		merge(a,si,mid,ei);
//		System.out.println(Arrays.toString(a));
	}
}
public static void merge(int[] a,int si,int mid,int ei)
{
	int s1=mid-si+1;
	int s2=ei-mid;
	int[] lta=new int[s1];
	int[] rta=new int[s2];
	for(int i=0;i<s1;i++)
	{
		lta[i]=a[si+i];
	}
	for(int i=0;i<s2;i++)
	{
		rta[i]=a[mid+1+i];
	}
	int i=0,j=0,k=si;
	while(i<s1&&j<s2)
	{
		if(lta[i]<rta[j])
		{
			a[k++]=lta[i++];
		}
		else
		{
			a[k++]=rta[j++];
		}
	}
	while(i<s1)
	{
		a[k++]=lta[i++];
	}
	while(j<s2)
	{
		a[k++]=rta[j++];
	}
//	System.out.println(Arrays.toString(a));
}

}
