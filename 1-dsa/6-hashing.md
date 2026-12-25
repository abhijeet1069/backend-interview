# Hashing

## LC 49: Group Anagrams 

HashMap can not only maintain one to one mapping, but can also be used group elements with
same properties.

```java
/*
Given an array of strings strs, group the anagrams together. You can return the answer in any order.

Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Insight : anagrams when sorted return the same string
HashMap
    |
    +--- "aet" → ["eat", "tea", "ate"]
    |
    +--- "ant" → ["tan", "nat"]
    |
    +--- "abt" → ["bat"]
**/

public List<List<String>> groupAnagrams(String[] strs) {
    Map<String,List<String>> map = new HashMap<>();
	for(String str : strs) {
		String key = sortString(str);
		List<String> valueList = map.getOrDefault(key, new ArrayList<String>());
		valueList.add(str);
		map.put(key, valueList);
	}
		
	return new ArrayList<>(map.values());
}
	
private String sortString(String str) {
	char[] arr = str.toCharArray();
	Arrays.sort(arr);
	return new String(arr);
}
```

## LC 242: Valid Anagram

```java
/*
Given two strings s and t, return true if t is an anagram of s, and false otherwise.

Example 1:
Input: s = "anagram", t = "nagaram"
Output: true

**/
public boolean isAnagram(String s, String t) {
    int[] nums = new int[26]; //optimisation: as only lowercase characters are used
        
    if(s.length() != t.length()) //optimisation
        return false;
        
    for(char c : s.toCharArray())
        nums[c-'a']++;
        
    for(char c : t.toCharArray())
        nums[c-'a']--;
        
    for(int num : nums) {
        if(num != 0)
        	return false;
    }
    return true;
}
```

## LC 128: Longest Consecutive Sequence

```java
/**
Given an unsorted array of integers nums, return the length of the longest 
consecutive elements sequence.

You must write an algorithm that runs in O(n) time.

Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
 * 
*/
public int longestConsecutive(int[] nums) {
	// optimization as multiple copies of same thing has no value here
    Set<Integer> lookupset = new HashSet<>(); 
    for(int num : nums)
        lookupset.add(num);
        
    int longest = 0;
    for(int num:lookupset){
        if (!lookupset.contains(num-1)){
            int current=num;
            int length=1;

            while(lookupset.contains(current+1)){
                current++;
                length++;
            }
            longest=Math.max(longest,length);

            if (longest > lookupset.size() / 2) //optimization
                break;
            }
        }
        return longest;
    }
```

## LC 560: Subarray Sum Equals K -> Prefix and Hashmap

This problem had quite a counter intutive approach.

```java
public int subarraySum(int[] nums, int k) {
    int prefSum = 0;
    int count = 0;
    Map<Integer,Integer> map = new HashMap<>();
    map.put(0, 1);
        
    for(int num : nums) {
        prefSum += num;
        count += map.getOrDefault(prefSum-k, 0);
        map.put(prefSum, map.getOrDefault(prefSum, 0)+1);
    }
    return count;
}
```

## LC 560: Subarray Sum Equals K

```java
/**
Given an array of integers nums and an integer k, return the total number of 
subarrays whose sum equals to k.

A subarray is a contiguous non-empty sequence of elements within an array.

Example 1:
Input: nums = [1,1,1], k = 2
Output: 2
* 
*/
public static int subarraySum(int[] nums, int k) {
    int prefSum = 0;
    int count = 0;
    Map<Integer,Integer> map = new HashMap<>();
    map.put(0, 1);
        
    for(int num : nums) {
        prefSum += num;
        count += map.getOrDefault(prefSum-k, 0);
        map.put(prefSum, map.getOrDefault(prefSum, 0)+1);
    }
    return count;
}
```

## LC 560: Subarray Sum Equals K

```java
/**
Given two strings s and t, determine if they are isomorphic.
Two strings s and t are isomorphic if the characters in s can be replaced to get t.

Example 1:
Input: s = "egg", t = "add"
Output: true

Example 2: //this is a special case, as it breaks 1-1 mapping and it not obvious
Input: s = "badc", t = "baba"
Output: false
 * 
*/
public boolean isIsomorphic(String s, String t) {
    char[] map = new char[128]; //ASCII map
    char[] revmap = new char[128]; //ASCII map
       
    if(s.length() != t.length())
        return false;
    
    for(int i = 0; i < s.length(); i++) {
        if(map[s.charAt(i)] == '\0' && revmap[t.charAt(i)] == '\0') { //default value of char
        	map[s.charAt(i)] = t.charAt(i);
        	revmap[t.charAt(i)] = s.charAt(i);
        }
        else {
        	char mapping = map[s.charAt(i)];
        	char revmapping = revmap[t.charAt(i)];
        	if(mapping != t.charAt(i) || revmapping != s.charAt(i))
        		return false;
        }
    }
    return true;
}
```