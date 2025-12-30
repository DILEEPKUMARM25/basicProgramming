package Leedcode;

import java.util.LinkedHashSet;

public class LongestSubString {
	public static void main(String[] args) {
	System.out.println(lengthOfLongestSubstring("pwwkew"));
}
	
	public static int lengthOfLongestSubstring(String s) {
        LinkedHashSet set=new LinkedHashSet<>();
        int i,back=0,max=0;
        for( i=0;i<s.length();i++)
        {

            while(set.contains(s.charAt(i)))
            {

                set.remove(s.charAt(back));
                back++;
            }
           
            set.add(s.charAt(i));
            max=Math.max(max,i-back+1);

        }

        return max;
    }

}
