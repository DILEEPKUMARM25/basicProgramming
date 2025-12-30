package company;

import java.util.Iterator;

public class Seq {

	public static void main(String[] args) {
		int n=100;
		seq(2,n);
	
	}

	private static void seq(int start, int n) {
		if(start>n)
			return;
		System.out.println(start +" ");
		seq( start+7, n);
	}
	
}
