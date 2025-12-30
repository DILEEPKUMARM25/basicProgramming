package company;

import java.util.*;

public class CompanyQuation {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int k = s.nextInt();
		// int k=10;
		
		String Str = "Work2Shop3";
		int mid = Str.length() / 2;
		
		String W1 = Str.substring(0, mid - 1);
		System.out.println(W1);
		
		String W2 = Str.substring(mid, Str.length() - 1);
		System.out.println(W2);
		
		int n1 = Str.charAt(mid - 1) - '0';
		System.out.println(n1);
		
		int n2 = Str.charAt(Str.length() - 1) - '0';
		System.out.println(n2);
		String Start = "";
		
		for (int i = 0; i < n1; i++) {
			Start += W1;
		}
		
		Start = Start + W2;
		String Final = "";
		for (int i = 0; i < n2; i++) {
			Final += Start;
		}
		System.out.println(Final);
		// WorkWorkShopWorkWorkShopWorkWorkShop
		if (k > 0 && k <= Final.length())
			System.out.println(Final.charAt(k - 1));
		else
			System.out.println("k value enter out of Range");
	}
}