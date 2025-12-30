package String;

public class CountPlaindrome {
	  public static void main(String[] args) {
	        String input = "malayalam";
	        PalindromeCounter. countPalindromes(input);
	    }

}
 class PalindromeCounter {

    // Method to check palindrome
    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public static void countPalindromes(String str) {
        int n = str.length();
        int count = 0;

        System.out.println("Palindromes found:");

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String sub = str.substring(i, j);
                if (sub.length() > 1 && isPalindrome(sub)) {
                    System.out.println(sub);
                    count++;
                }
            }
        }

        System.out.println("Total palindromes: " + count);
    }

  
}
