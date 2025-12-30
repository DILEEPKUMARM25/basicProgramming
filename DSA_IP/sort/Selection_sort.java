package DSA_IP.sort;

import java.util.Arrays;

public class Selection_sort {
	public static void main(String[] args) {
	int[] arr= {1,5,3,2,4,7,6,8};
	for(int i=0;i<arr.length;i++)
	{
		int min=i;
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[j]<arr[min])
			{
				min=j;
			}
		}
		int temp=arr[i];
		arr[i]=arr[min];
		arr[min]=temp;
	}
	System.out.println(Arrays.toString(arr));
}
}
