package StringBuilder;

public class String_Builder {
	public static void main(String[] args) {
		String a="bcsabc";
		int[] arr=new int[126];
		for(int i=0;i<a.length();i++)
		{
			char ch=a.charAt(i);
			arr[ch]++;
			if(arr[i]==1)
			{
				System.out.println((char)i);
				break;
			}
			
		}
//		for(int j=0;j<arr.length;j++)
//		{
//			if(arr[j]>0)
//				System.out.println((char)j);	
//		}
	}
		


}
