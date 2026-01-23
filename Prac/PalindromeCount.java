package Prac;

public class PalindromeCount {
	public static void main(String[] args) {
        String paragraph = "madam level radar civic kayak";
        char requiredChar = 'a';
        String word = "";
        int count = 0;
        for (int i = 0; i <= paragraph.length(); i++) {
            // If space or end of string → word completed
            if (i == paragraph.length() || paragraph.charAt(i) == ' ') {
                if (word.length() > 0) {
                    // Check palindrome
                    boolean isPalindrome = true;
                    int start = 0;
                    int end = word.length() - 1;
                    while (start < end) {
                        if (word.charAt(start) != word.charAt(end)) {
                            isPalindrome = false;
                            break;
                        }
                        start++;
                        end--;
                    }
                    // Check required character
                    boolean hasChar = false;
                    for (int j = 0; j < word.length(); j++) {
                        if (word.charAt(j) == requiredChar) {
                            hasChar = true;
                            break;
                        }
                    }
                    if (isPalindrome && hasChar) {
                        count++;
                    }
                }
                word = ""; // reset word
            } else {
                word = word + paragraph.charAt(i);
            }
        }
        System.out.println("Palindrome count: " + count);
    }
}
