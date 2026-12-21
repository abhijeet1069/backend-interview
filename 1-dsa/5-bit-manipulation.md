# BIT manipulation

## XOR commutative, LC 136 Single number

Following property of XOR is used in this problem

1) a^a = 0
2) a^0 = a
3) a^b = b^a //commutative
4) (a^b)^c = a^(b^c) //associative

Using these properties, same numbers cancel out in pairs except the single one

```java
/*
Given a non-empty array of integers nums, every element appears twice except for one. 
Find that single one.

Input: nums = [2,2,1]
Output: 1
**/
public int singleNumber(int[] nums) {
    int res = nums[0];
    for(int i = 1; i < nums.length; i++)
        res ^= nums[i];
    return res;
}
```

## Even numbers

Here, its checking whether the last bit is 0 or not. If its 0 its even else odd,
which is much faster operation than modulus

```java
static boolean isEven(int n){
    return (n & 1) == 0;
}
```

## Brian Kernighan's algorithm, LC 191 Number of Bits

My solution is the standard bit shifting approach. 
If n is negative, my code never stops. also my solution even in best case will always run 
number of bit times as it will check each bit. For ex for int it runs 32 times.

```java
/**
Given a positive integer n, write a function that returns the number of set bits in its binary 
representation (also known as the Hamming weight).

Input: n = 11
Output: 3

Explanation:
The input binary string 1011 has a total of three set bits.
*/

//not an optimised solution
public int hammingWeight(int n) {
    int ctr = 0;
	while(n != 0) {
        ctr += n&1;
        n = n >> 1;
    }
    return ctr;
}

//optimised solution
public int hammingWeight(int n) {
    int ctr = 0;
	while(n > 0 ) {
        n &= (n-1);
        ctr++;
    }
    return ctr;
}
```

## Dynamic programing, LC 338 Counting Bits

This uses a beautiful pattern.
ans[2i] = ans[i] //as multiplying by 2 is only left shiting
ans[2i+1] = ans[i]+1 //as you add 1 more but in odd numbers.

```java
/**
 Given an integer n, return an array ans of length n + 1 such that for each i (0 <= i <= n), ans[i] 
 is the number of 1's in the binary representation of i.

Input: n = 2
Output: [0,1,1]
Explanation:
0 --> 0
1 --> 1
2 --> 10
*/

//a highly optimised version
public int[] countBits(int n) {
	int[] dp = new int[n+1];
	dp[0] = 0;
	for(int i = 1; i<= n; i++)
	    dp[i] = dp[i>>1]+(i&1);
	return dp;
    }
```

## LC 190 Reverse Bits

```java
/**
Reverse bits of a given 32 bits signed integer.

Input: n = 43261596
Output: 964176192

Integer	    Binary
43261596	00000010100101000001111010011100
964176192	00111001011110000010100101000000
 * 
*/
public int reverseBits(int n) {
    int res = 0;
    //only 31 shifts for a 32 bit integer, else last one will overflow
    for(int i = 1; i <= 31; i++) {
    	res |= (n&1);
    	res <<= 1;
    	n >>>= 1;
    }
    return res;
}
```

##  LC 268 Missing Number

```java
/**
Given an array nums containing n distinct numbers in the range [0, n], return the only number 
in the range that is missing from the array.

Input: nums = [3,0,1]
Output: 2

Explanation:
n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in 
the range since it does not appear in nums.
 * 
*/
public int missingNumber(int[] nums) {
    int n = nums.length;
	int sum = (n*(n+1))/2;
	for(int num : nums)
		sum -= num;
    return sum;
}
```

## Adder circuits logic , LC 371: Sum of Two Integers

```java
/**
Given two integers a and b, return the sum of the two integers without using the operators + and -.

Example 1:
Input: a = 1, b = 2
Output: 3

 * 
*/
public int getSum(int a, int b) {
	while(b != 0) {
		int sum = a^b;
		int carry = (a&b) << 1;
		a = sum;
		b = carry;
	}
	return a;
}
```

## Bit masking, LC78 Subsets

```java
/*
Given an integer array nums of unique elements, return all possible subsets (the power set).
The solution set must not contain duplicate subsets. Return the solution in any order.

Example 1:
Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
**/

public List<List<Integer>> subsets(int[] nums) {
    int n = nums.length;
	List<List<Integer>> result = new ArrayList<>();
	for(int mask = 0; mask < (1 << n); mask++) { //2^n subsets
	    List<Integer> temp = new ArrayList<>();
		for(int i = 0; i < n; i++) { //check each bit of 0 to 2^n-1
			if((mask & (1 << i)) != 0)
				temp.add(nums[i]);
		}
	result.add(temp);
	}
    return result;
    }
```