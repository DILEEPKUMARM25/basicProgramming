package DSA_IP.sorting;

import java.util.Arrays;

public class Quick_sort {
	public static int partition(int[] arr,int si,int ei)
	{
		int pivot=ei;
		int j=si-1;
		for(int i=si;i<ei;i++)
		{
			if(arr[i]<arr[pivot])
			{
				j++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		int temp=arr[j+1];
		arr[j+1]=arr[ei];
		arr[ei]=temp;
		
		
		return j+1;
	}
	static void quickSort(int[] arr,int si,int ei)
	{
		if(si<ei)
		{
			int pivot=partition(arr,si,ei);
			quickSort(arr, si, pivot-1);
			quickSort(arr, pivot+1, ei);
		}
	}
	public static void main(String[] args) {
		int arr[]= {3,4,8,2,7,1,6};
		quickSort(arr, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
}
