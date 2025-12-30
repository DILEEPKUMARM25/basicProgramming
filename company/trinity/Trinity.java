package company.trinity;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Trinity {
	public static void main(String[] args) {
		String[] str= {"hii","hii","hii","helllo","byr","Aaa","Aaa"};
	LinkedHashMap<String, Integer> map=new LinkedHashMap<String, Integer>();
		for (String string : str) {
			map.put(string ,map.getOrDefault(string, 0)+1);
		}
		
		System.out.print(map + " ");
	}

}
