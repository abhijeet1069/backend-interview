# Sliding Window

- Pattern 1: Find the minimum window satisfying a condition

Example: Minimum Window Substring.

Intuition: Make the window valid, then make it as small as possible.

- Pattern 2: Find the maximum window satisfying a condition

Example: Longest Substring Without Repeating Characters.

Intuition: Make the window valid, then expand it as much as possible.

- Pattern 3: Fixed-size sliding window

Example: Maximum sum of any subarray of size k.

Here, the window size is predetermined.


## Sliding Window of fixed length, LC 643 Max Avg Subarray 1 

```java
/**
Find a contiguous subarray whose length is equal to k that has the maximum average value 
and return this value. 

Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
*/
public double findMaxAverage(int[] nums, int k) {
    int sum = 0;
    int maxSum = 0;
    //calculate initial sum, here window is fixed
    for(int i = 0; i < k; i++)
        sum += nums[i];

    maxSum = sum;
        
    for(int i = k; i < nums.length; i++) {
        sum = sum+nums[i]-nums[i-k]; //extend the window and find max
        maxSum = Math.max(maxSum, sum);
    }
        
    return (double)maxSum/k;
}
```

## Sliding window of variable size, LC 3 Longest Substring Without Repeating Characters 


```java
/**
 * Given a string s, find the length of the longest substring without duplicate characters.
 * 
 * Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also 
correct answers.
*/

    public int lengthOfLongestSubstring(String s) {
		Set<Character> set = new HashSet<>();
		int result = 0;
		for(int l = 0, r = 0; r < s.length(); r++) {
			//reduce until no duplicates
            while(set.contains(s.charAt(r))) {
        		set.remove(s.charAt(l));
				l++;
        	}
			result = Math.max(result, r-l+1);
			set.add(s.charAt(r));
        }
		return result;
    }
```

## LC 424 Longest Repeating Character Replacement


```java
/**
 * You are given a string s and an integer k. You can choose any character of the string and 
 * change it to any other uppercase English character. You can perform this operation at most 
 * k times.

Return the length of the longest substring containing the same letter you can get after 
performing the above operations.

Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
 * 
*/

public int characterReplacement(String s, int k) {
    int[] freq = new int[26];
    int l = 0, maxFreq = 0, maxLen = 0;
    for(int r = 0;r < s.length(); r++){
        char c = s.charAt(r);
        freq[c-'A']++;
        //its interesting maxFreq never updates inside while loop
        maxFreq = Math.max(maxFreq,freq[c-'A']);
        while((r-l+1) - maxFreq > k){
            freq[s.charAt(l)-'A']--;
            l++;
        }
        maxLen = Math.max(maxLen,r-l+1);
    }
    return maxLen;
}
```

## LC 567 Permutation in String

```java
/**
 * Return true if one of s1's permutations is the substring of s2.
 * 
 * Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").

This problem uses sliding window of fixed size pattern,
where the window size is the length of smaller string
*/

public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;

        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26];
        
        //build initial frequency
        for (int i = 0; i < s1.length(); i++) {
            s1Freq[s1.charAt(i) - 'a']++;
            s2Freq[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1Freq, s2Freq))
            return true;

        for (int l = 0, r = s1.length(); r < s2.length(); l++, r++) {
            s2Freq[s2.charAt(l) - 'a']--;
            s2Freq[s2.charAt(r) - 'a']++;

            if (Arrays.equals(s1Freq, s2Freq))
                return true;
        }
        return false;
    }
```

## LC 209 Minimum Size Subarray Sum

```java
/**
Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.

Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

Input: target = 11, nums = [1,2,3,4,5]
Output: 3
Explanation: The subarray [3,4,5] has the minimal length under the problem constraint.
*/
public int minSubArrayLen(int target, int[] nums) {
        int sum = 0, l = 0;
        int minlen=Integer.MAX_VALUE;
        for(int r = 0; r < nums.length; r++){
            sum += nums[r];
            while(sum >= target){
                minlen=Math.min(minlen,r-l+1);
                sum -= nums[l];
                l++;
            }
        }
        if(minlen == Integer.MAX_VALUE)
            return 0;
        else
            return minlen;
    }
```

## LC 76 Min Window Substring

```java
/**
 * Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".
 * 
 * Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.

Here we need to return the subarray, and we can't compare all the window 
elements. So, the optimisation of required is used.
 * 
*/

public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        int[] freq = new int[128];
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int required = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            if (freq[c] > 0) {
                required--;
            }
            freq[c]--;

            while (required == 0) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }

```

## LC 239 Sliding Window Maximum

```java
/**
 * You are given an array of integers nums, there is a sliding window of size k which is moving from the very 
 * left of the array to the very right. You can only see the k numbers in the window. Each time the sliding 
 * window moves right by one position.

Return the max sliding window.

Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
 * 
*/
public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> deque = new ArrayDeque<>();
    int[] res = new int[nums.length-k+1];

    for(int i = 0; i < nums.length; i++){
        
        //removes left side of window
        while (!deque.isEmpty() && deque.peekFirst() <= i-k)
            deque.removeFirst();
        
        //remove smaller elements from last
        while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i])
            deque.removeLast();

        deque.addLast(i);

        if(i >= k-1)
            res[i-k+1] = nums[deque.peekFirst()];
    }
        return res;
    }
```