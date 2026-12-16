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