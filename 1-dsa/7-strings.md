# String

## LC 125: Valid Palindrome

```java
/**
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters 
and removing all non-alphanumeric characters, it reads the same forward and backward. 
Alphanumeric characters include letters and numbers.

Given a string s, return true if it is a palindrome, or false otherwise.

Example 1:
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

Example 2:
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.
 * 
*/
public boolean isPalindrome(String s) {
    int l = 0, r = s.length()-1;
    while(l < r) {
        //skip non alphanumeric stuff and stay within bounds
        while(l < s.length() && !Character.isLetterOrDigit(s.charAt(l)))
        	l++;
        while(r >= 0 && !Character.isLetterOrDigit(s.charAt(r)))
        	r--;
        if(l < r && 
        	Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r)))
        		return false;
        l++;
        r--;
    }
    return true;
}
```