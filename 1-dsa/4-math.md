# Math and Number Theory

## If else priority, LC 412 Fizz Buzz

```java
/**
Given an integer n, return a string array answer (1-indexed) where:

answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
answer[i] == "Fizz" if i is divisible by 3.
answer[i] == "Buzz" if i is divisible by 5.
answer[i] == i (as a string) if none of the above conditions are true.

Example 1:
Input: n = 3
Output: ["1","2","Fizz"]

Input: n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
*/

public List<String> fizzBuzz(int n) {
    List<String> list = new ArrayList<>();
    for(int i = 1; i <= n; i++){
        if(i%15 == 0) //this has to be priority 1, if it goes below, will never be executed
            list.add("FizzBuzz");
        else if(i%3 == 0)
            list.add("Fizz");
        else if(i%5 == 0)
            list.add("Buzz");
        else
            list.add(Integer.toString(i));
        }
    return list;
    }
```

## Reverse a number, LC 9 Palindrome Number

```java
/**
Given an integer x, return true if x is a palindrome, and false otherwise.

Example 1:
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.

Example 2:
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. 
Therefore it is not a palindrome.
*/

public boolean isPalindrome(int x) {
		if(x < 0)
            return false; //negative numbers will always return false
		return x == reverse(num);
    }
	
    // this logic reverses negative numbers also
	private int reverse(long num) {
		long reverse = 0;
		while(num != 0) {
			reverse  = (reverse*10) + (num%10); 
			num /= 10;
		}
		return reverse;
	}
```

## Java primtive types and sizes

* int
    * size - 32 bits
    * Value Range -  -2,147,483,648 to 2,147,483,647 (-2^31 to 2^31-1)
    * Default value -  0

* long
    * size - 64 bits
    * Value Range -  -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 (-2^63 to 2^63-1)
    * Default value -  0L

* float
    * size - 32 bits
    * Value Range -  6-7 digits of precision
    * Default value -  0.0f

* double
    * size - 64 bits
    * Value Range -  15-17 digits of precision
    * Default value -  0.0fd

* char
    * size - 16 bits
    * Value Range -  0 - 65,535 (\u0000 to \uffff)
    * Default value -  \u0000

## Preventing overflow, LC 7 Reverse Integer

```java
/**
 * Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the 
 * value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.

Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 * 
Example 1:
Input: x = 123
Output: 321

Example 2:
Input: x = -123
Output: -321

Reverse goes in below order.
Suppose, num = 123

reverse = 0;
reverse = 0*10+3 = 3 //check
reverse = 3*10+2 = 32 //check
reverse = 32*10+1 = 321

So, for reverse to not overflow it has to be checked with Integer.MAX_VALUE/10
* 
*/

public int reverse(int num) {
    int reverse = 0;
    while(num != 0){
        int digit = num % 10;
        num /= 10;
        
        // Integer.MIN_VALUE = 2147483647. If reverse = 214748364
        // appending any digit greater than 7 will overflow
        if (reverse > Integer.MAX_VALUE/10 ||
            (reverse == Integer.MAX_VALUE/10 && digit > 7))
                return 0;

        // Integer.MIN_VALUE = -2147483648. If reverse = -214748364
        // appending any digit greater than 8 will overflow
        if (reverse < Integer.MIN_VALUE/10 ||
            (reverse == Integer.MIN_VALUE/10 && digit > 8)) 
                return 0;

        //this step increases the size of reverse so check before for overflow
        reverse = reverse*10 + digit; 
    }
    return reverse;
}
```

## Floyd Cycle detection algorithm, LC 202 Happy Number

```java
/**
Write an algorithm to determine if a number n is happy.

A happy number is a number defined by the following process:

Starting with any positive integer, replace the number by the sum of the squares of its digits.
Repeat the process until the number equals 1 (where it will stay), or it loops endlessly 
in a cycle which does not include 1.
Those numbers for which this process ends in 1 are happy.

Return true if n is a happy number, and false if not.

Example 1:
Input: n = 19
Output: true
Explanation:
1^2 + 9^2 = 82
8^2 + 2^2 = 68
6^2 + 8^2 = 100
1^2 + 0^2 + 0^2 = 1

Example 2:
Input: n = 2
Output: false
 * 
*/

public class HappyNumber {
    //used as a cache
	static Map<Integer,Integer> map = new HashMap<>();
	
    //uses floyd cycle detection algorithm
	public boolean isHappy(int n) {
		
		int slow = n, fast = n;
        //will have to use do-while loop 
        // as normal while loop will fail in first try itself as slow and fast are both equal 
		do{
        	slow = getNext(slow);
        	fast = getNext(getNext(fast));
        }while(slow != fast);
        
        //once you reach 1 you can't escape it, you will keep getting one
        return slow == 1;
    }
	
	
	private int getNext(int num) {
		if(map.containsKey(num))
			return map.get(num);
		map.put(num, sumOfSquares(num));
		return map.get(num);
	}

	//returns sum of squares of digits
	private int sumOfSquares(int num) {
		int sum = 0;
		while(num != 0) {
			int dig = num%10;
			sum += dig*dig;
			num /= 10;
		}
		return sum;
	}
}
```

## Fast Exponentiation, LC 50 Pow(x,n)

```java
/**

Fast exponentiation (binary exponentiation) is an algorithm to calculate powers efficiently.

a^n = (a^(a/2))^2 ; if n is even
a^n = a*(a^(n-1/2))^2 ; if n is odd

This reduces number of operations from O(n) to O(log n)

Implement pow(x, n), which calculates x raised to the power n (i.e., xn). 

Example 1:
Input: x = 2.00000, n = 10
Output: 1024.00000

Example 2:
Input: x = 2.10000, n = 3
Output: 9.26100

Example 3:
Input: x = 2.00000, n = -2
Output: 0.25000
Explanation: 2-2 = 1/22 = 1/4 = 0.25
**/

public double myPow(double x, int n) {
	double res = 1.0;
    //converted to long to prevent the case of Integer.MIN_VALUE
    //also casting of input param to 
	long exp = Math.abs((long)n); 
	while (exp > 0) {
		if ((exp & 1) == 1) // if odd
			res *= x;
		x *= x;
		exp /= 2;
	}
	return n < 0 ? 1.0/res : res;
}

// modular exponentiation
public static long modPow(long base, long exp, long mod) {
    long result = 1;
    base %= mod;

    while (exp > 0) {
        if (exp % 2 == 1) {
            result = (result * base) % mod;
        }

        base = (base * base) % mod;
        exp /= 2;
    }

    return result;
}
```

## Binary Search, LC 69 Sqrt(x)

```java
/**
Given a non-negative integer x, return the square root of x rounded down to 
the nearest integer. The returned integer should be non-negative as well.

You must not use any built-in exponent function or operator.

Example 1:
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.

Example 2:
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest 
integer, 2 is returned.

**/

public int mySqrt(int x) {
    int low = 0, high = x;
    int ans = 0;
    while(low <= high) {
        int mid = low + (high-low)/2;
        // problem comes for numbers which are not perfect squares like 7
        // also casting long is essential, as mid*mid will overflow 32 bits
        if((long)mid*mid <= x) {
        	ans = mid; //keep on updating ans with higher values
        	low = mid+1; //search right half
        }
        else
        	high = mid-1; //search left half
        }
        return ans;
    }
```

## Newton-Raphson method, LC 69 Sqrt(x)

![Newton Raphson method](images/newton.jpg)

```java
public int sqrtNewtonRaphson(int x) {
	long y = x; //inital guess, also made long to prevent overflow
	while(y*y > x) {
		y = (y+x/y)/2;
	}
	return (int)y;
}
```

## Eratosthenes Sieve, LC 204 Count Primes

```java
/*
Given an integer n, return the number of prime numbers that are strictly less than n.

Input: n = 10
Output: 4
Explanation: There are 4 prime numbers less than 10, they are 2, 3, 5, 7.

Remember the 3 Optimisations
**/

public int countPrimes(int n) {
	if(n < 2)
		return 0;
	boolean[] prime = new boolean[n+1];
	Arrays.fill(prime, true);
	prime[0] = false; 
	prime[1] = false;
	for(int i = 2; i*i <= n; i++) { // i*i is also a good optimisation
		if (!prime[i]) //good optimization
	        continue;
		for(int j = i*i; j <= n; j+= i) //i*i is a good optimization
			prime[j] = false;
	}
		
	int ctr=0;
	//<= removed, as question asked for strictly less than n 
	for(int i = 2; i < n; i++) {
		if(prime[i])
			ctr++;
	}
	return ctr;
    }
```

## Horner's Rule, LC 171 Excel Sheet Column Number

```java 
/**
Given a string columnTitle that represents the column title as appears in an Excel sheet, return its corresponding column number.

For example:

A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28 
...

Optimisation : Here Horner's rule can be applied
ABC = 1*26^2 + 2*26*1 + 3

Instead, of using Math.pow
res = 0
res = 26*res+ 1 = 26*0+ 1
res = 26*res + 2 = 26^1*1 + 2
res = 26*res + 3 = 26^2*1 + 26^1*2 + 3
**/

 public int titleToNumber(String columnTitle) {
		int result = 0;
		for(int i = 0; i < columnTitle.length(); i++) {
			result = result*26 + columnTitle.charAt(i)-64; //far better than Math.pow
		}
		return result;
    }

```

## Coin change greedy algorithm, LC 12 Integer to Roman

```java
/**
Given an integer, convert it to a Roman numeral.

Input: num = 3749

Output: "MMMDCCXLIX"

Explanation:

3000 = MMM as 1000 (M) + 1000 (M) + 1000 (M)
 700 = DCC as 500 (D) + 100 (C) + 100 (C)
  40 = XL as 10 (X) less of 50 (L)
   9 = IX as 1 (I) less of 10 (X)
Note: 49 is not 1 (I) less of 50 (L) because the conversion is based on decimal places
**/

// a beautiful greedy based approach, similar to coin change problem
public String intToRoman(int num) {
	int[] val = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
	String[] roman = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
		
	int curr = 0;
	StringBuilder sb = new StringBuilder();
	while(num != 0 ) {
		if(num >= val[curr]) {
			sb.append(roman[curr]);
			num -= val[curr];
		}
		else
			curr++;
	}
	return sb.toString();
}

```

## LC 13 Roman to Integer

```java
/**
Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.

Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
For example, 2 is written as II in Roman numeral, just two ones added together. 12 is written as XII, 
which is simply X + II. The number 27 is written as XXVII, which is XX + V + II.

Given a roman numeral, convert it to an integer.

Example 1:
Input: s = "LVIII"
Output: 58
Explanation: L = 50, V= 5, III = 3.

Example 2:
Input: s = "MCMXCIV"
Output: 1994
Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.

There are two main insights to the problem.
a) start from back
b) if the left roman numeral has smaller value then decrement else increment
**/


class RomanToInteger {
	
	static Map<Character,Integer> romanMap = Map.of(
			'I',1,
			'V',5,
			'X',10,
			'L',50,
			'C',100,
			'D',500,
			'M',1000);
	
	public int romanToInt(String s) {
		int len = s.length();
        int rVal = 0;
		int sum = 0;
        for(int i = len-1; i >= 0; i--) {
        	int currVal = romanMap.get(s.charAt(i));
        	if(currVal >= rVal)
        		sum += currVal;
        	else
        		sum -= currVal;
        	rVal = currVal; //store the last character
        }
        return sum;
    }
}

```

## GCD

The Greatest Common Divisor(GCD) of two integers is the largest positive integer that divides
both numbers without leaving a remainder.

Euclid's Algorithm : gcd(a,b) = gcd(b, a mod b)

```java
// O(log(min(a,b)))
public static int gcd(int a, int b){
	while(b != 0){
		int r = a%b;
		a = b;
		b = r;
	}
	return a;
}
// LCM(a,b) * GCD(a,b) = |a x b|
```

## Modular Arithmetic

Modular arithmetic is often described as clock arithmetic. It deals with remainders after
division.

Suppose we divide 17 by 5,
17 = 5 x 3 + 2
We write, 17 mod 5 = 2
Or, 17 ≡ 2 (mod 5)

### Congruence

Two integers a and b are conguent modulo m if their difference is divisible by m
 If a ≡ b (mod m)
 m | (a-b)

 Think of all integers as belonging to remainder groups.

 For modulo 5, the groups are:
 - Remainder 0 : ...,-10,-5,0,5,10,15,...
 - Remainder 1 : ...,-9,-4,1,6,11,16,...
 - Remainder 2 : ...,-8,-3,2,7,12,17,...
 - Remainder 3 : ...,-7,-2,3,8,13,18,...
 - Remainder 4 : ...,-6,-1,4,9,14,19,,...

 ### Rules of modular arithmetic

 You can reduce numbers modulo m at intermediate steps rather than working with enormous
 numbers.

 - Addition : (a+c)mod m = ((a mod m) + (c mod m)) mod m
 - Subtraction : (a-c)mod m = ((a mod m) - (c mod m)) mod m
 - Multiplication : (a*c)mod m = ((a mod m) * (c mod m)) mod m
 - Exponentiation : (a^n)mod m = ((a mod m) ^ n) mod m

 ### Modular arithmetic in Java

 Java provides the % operator for reaminder.


 ```java
System.out.println(17 % 5);  // 2
System.out.println(23 % 10); // 3

//Java preserves the sign of the dividend
System.out.println(-17 % 5); // -2

// mathematical modulo
System.out.println(Math.floorMod(-17, 5)); // 3
 ```

### Modular inverse

In modular arithmetic, the inverse of a modulo m is a number x satisfying:
ax ≡ 1 (mod m)

Suppose we need to find inverse of 3 modulo 7,
We need, 3x ≡ 1 (mod 7)

3*5 ≡ 1 (mod 7)

A modular inverse only exists iff, gcd(a,m) ≡ 1

## Prime factorization

Prime factorization is the process of expressing a postive integer
as a product of prime numbers.For ex, 60 = 2 x 2 x 3 x 5

This is also called the Fundamental Theorem of Arithmetic : every integer greater than 1 can be expressed
uniquely as a product of primes.

A prime number is a positive integer greater than 1 that has exactly two positive divisors: 1 and itself.

```java
public static void primeFactorization(int n) {
    for (int i = 2; i <= n / i; i++) {
        while (n % i == 0) {
            System.out.println(i);
            n /= i;
        }
    }

    if (n > 1) {
        System.out.println(n);
    }
}
```