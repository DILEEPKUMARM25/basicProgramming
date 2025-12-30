package company;

public class MaxWater {
	public static void main(String[] args) {
		int[] arr= {1,2,8,5,4,8,3,7,8};
		int fp=0,lp=0,le=arr[0],pm=0,max=0;
		int fe=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(fe<arr[i])
			{
				fe=arr[i];
			
				fp=i;
				
			}
			
		}
//		System.out.println(fe);
//		System.out.println(fp);
		
		for(int i=fp+1;i<arr.length;i++) {
			pm=arr[i]*(i-fp);  //8,6,5,4,8,3,7
			System.out.println(pm);
		max=Math.max(max, pm);
		System.out.println(max);
		}
		
//		System.out.println(max);
		
	}

}
