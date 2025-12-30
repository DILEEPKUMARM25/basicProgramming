package Collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class AllInOne {
public static void main(String[] args) {
	int[] arr= {1,2,1,5,3,1,5,2,6,7};
//	arrFeq(arr);
//	arrDup(arr);
//	arrUni(arr);
	remDup(arr);
//	remUni(arr);
	
	
//	String
	
	String str="Programming language";
	char[] ch=str.toCharArray();
//	strFrq(ch);
//	strDup(ch);
//	strUni(ch);
//	strRemDup(ch);
//	strRemUni(ch);
	
//	Sentence
	
	String Sen="Hi Hi How are you are Hi Hello Bye Bye";
	String[] sen=Sen.split(" ");
//	senFrq(sen);
//	senDup(sen);
//	senUni(sen);
//	senRemDup(sen);
//	senRemUni(sen);
	
	
	
//	number
	
	int no=579538232;
//	noFrq(no);
//	noDup(no);
//	noUni(no);
//	noRemDup(no);
//	noRemUni(no);
	
}

public static void arrFeq(int[] arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	for(int no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		System.out.println(key+ "->"+value);
	});
	
}
public static void noFrq(int no) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	while(no!=0){
		int rem=no%10;
		map.put(rem, map.getOrDefault(rem, 0)+1);
		no=no/10;
	}
	
	map.forEach((key,value)->{
		System.out.println(key+ "->"+value);
	});
	
}

public static void strFrq(char[] arr) {
	
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(char no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		System.out.println(key+ "->"+value);
	});
	
}

public static void senFrq(String[] arr) {
	
	Map<String,Integer> map=new LinkedHashMap<String,Integer>();
	for(String no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		System.out.println(key+ "->"+value);
	});
	
}
public static void arrDup(int[] arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	for(int no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value>1)
		System.out.println(key+ "->"+value);
	});
	
}
public static void noDup(int arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	while(arr!=0) {
		int no=arr%10;
		map.put(no, map.getOrDefault(no, 0)+1);
		arr=arr/10;
	}
	
	map.forEach((key,value)->{
		if(value>1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void strDup(char[] arr) {
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(char no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value>1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void senDup(String[] arr) {
	Map<String,Integer> map=new LinkedHashMap<String,Integer>();
	for(String no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value>1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void arrUni(int[] arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	for(int no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value==1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void noUni(int arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	while(arr!=0) {
		int no=arr%10;
		map.put(no, map.getOrDefault(no, 0)+1);
		arr=arr/10;
	}
	
	map.forEach((key,value)->{
		if(value==1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void strUni(char[] arr) {
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(char no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value==1)
		System.out.println(key+ "->"+value);
	});
	
}
public static void senUni(String[] arr) {
	Map<String,Integer> map=new LinkedHashMap<String,Integer>();
	for(String no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value==1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void remUni(int[] arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	for(int no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value!=1)
		System.out.println(key+ "->"+value);
	});
	
}
public static void noRemUni(int arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	while(arr!=0) {
		int no=arr%10;
		map.put(no, map.getOrDefault(no, 0)+1);
		arr=arr/10;
	}
	
	map.forEach((key,value)->{
		if(value!=1)
		System.out.println(key+ "->"+value);
	});
	
}
public static void strRemUni(char[] arr) {
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(char no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value!=1)
		System.out.println(key+ "->"+value);
	});
	
}

public static void senRemUni(String[] arr) {
	Map<String,Integer> map=new LinkedHashMap<String,Integer>();
	for(String no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		if(value!=1)
		System.out.println(key+ "->"+value);
	});
	
}


public static void remDup(int[] arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	for(int no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		
		System.out.println(key);
	});
	
}

public static void strRemDup(char[] arr) {
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(char no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		
		System.out.println(key);
	});
	
}

public static void noRemDup(int arr) {
	Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	while(arr!=0) {
		int no=arr%10;
		map.put(no, map.getOrDefault(no, 0)+1);
		arr=arr/10;
	}
	
	map.forEach((key,value)->{
		
		System.out.println(key);
	});
	
}

public static void senRemDup(String[] arr) {
	Map<String,Integer> map=new LinkedHashMap<String,Integer>();
	for(String no:arr) {
		map.put(no, map.getOrDefault(no, 0)+1);
	}
	
	map.forEach((key,value)->{
		
		System.out.println(key);
	});
	
}




}
