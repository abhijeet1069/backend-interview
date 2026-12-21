# Arrays

I am noticing that Leetcode is all about finding patterns. And read questions in between
the lines. Purposefully, it will make you deviate. 

## LC 1 Two Sum

```java
/**
 * You are given an array of integers nums and an integer target, return indices of the 
 * two numbers such that they add up to target.
 * 
 * Input: nums = [2,7,11,15], target = 9
   Output: [0,1]
   Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
**/
public int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> posMap = new HashMap<>();
    posMap.put(nums[0],0);
    for(int i = 1; i < nums.length; i++){
        int complement = target - nums[i];
        //this is the optimisation, its finding complement of already visited elements
        //not on complete array
        if(posMap.containsKey(complement)) 
            return new int[]{i,posMap.get(complement)};
            posMap.put(nums[i],i);
        }
        return new int[]{};
    }
```
## LC 167 Two Sum II - Input Array Is Sorted

```java
/**
You are given a 1-indexed array of integers numbers that is already sorted in non-decreasing order.

Find two numbers such that they add up to a specific target number. Let these two numbers be numbers[index1] and numbers[index2] where 1 <= index1 < index2 <= numbers.length.

Return the indices of the two numbers index1 and index2 as an integer array [index1, index2] of length 2.

Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].
 * 
*/

// these techniques only work on sorted array
	public int[] twoSum(int[] numbers, int target) {
		int l = 0, r = numbers.length-1;
		while(l < r) {
			int sum = numbers[l] + numbers[r];
			if(sum == target)  //return as soon as equal, priority 1
				return new int[] {l+1,r+1};
			else if(sum > target) //reduce the sum 
				r--;
			else //increment the sum
				l++; 
		}
		return new int[] {};
    }

```


## LC 121 Best Time to Buy and Sell Stock

```java
/**
You are given an array prices where prices[i] is the price of a given 
stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and 
choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot 
achieve any profit, return 0.

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
*/
public int maxProfit(int[] prices) {
    int buy = prices[0];
    int profit = 0;
    for(int i = 1; i < prices.length; i++){
        int sell = prices[i];
        //optmisation : reduce the buying cost and increase the profit
        //use sell as the pointer that traverses array
        profit = Math.max(profit,sell-buy);
        buy = Math.min(buy,prices[i]);
    }
    return profit;
}
```

## LC 217 Contains Duplicate

First intuition is to use a HashMap and check count, but its a wrong abstraction. 
Used a HashSet and running time reduced to half. If you read carefully, this problem 
is essentially checking membership, but disguising itself as counting.

```java
/**
Given an integer array nums, return true if any value appears at least twice 
in the array, and return false if every element is distinct.
 
Input: nums = [1,2,3,1]
Output: true
   
Input: nums = [1,2,3,4]
Output: false

Explanation:
The element 1 occurs at the indices 0 and 3.
 * 
*/

public boolean containsDuplicate(int[] nums) {
    //optimisation is using HashSet, at first it feels its a HashMap question
    // but this is asking membership not count
    Set<Integer> set = new HashSet<>(); 
    for(int num : nums){
        if(set.contains(num))
            return true;
        set.add(num);
        }
    return false;
    }
```

## Prefix Suffix Sum, LC 238 Product of Array Except Self

```java
/**
Given an integer array nums, return an array answer such that answer[i] is equal 
to the product of all the elements of nums except nums[i].

(hint->) The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.

Input: nums = [1,2,3,4]
Output: [24,12,8,6]

Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
*/
public int[] productExceptSelf(int[] nums) {
		//more optimized solution than allocating prefix and suffix array
		int prefixProduct = 1;
        int[] result = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
        	result[i] = prefixProduct;
        	prefixProduct *= nums[i]; //this is intelligent, as avoided using i-1
        }
        
        int suffixProduct = 1;
        for(int i = nums.length-1; i >= 0; i--) {
        	result[i] *= suffixProduct; //combined prefix and suffix
        	suffixProduct *= nums[i];
        }
        return result;
    }
```
## LC 53 Maximum Subarray

Kadane Algorithm - finds max subarray

```java
/**
 * Given an integer array nums, find the subarray with the largest sum, and 
 * return its sum.
 * 
Example 1:
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.

Kadane is interesting as at each loop it asks whether current element is contributing more
or extending subarray is more 
 * 
*/
public int maxSubArray(int[] nums) {
        int max = nums[0];
        int maxEnding = nums[0]; //the maximum sum of a contiguous subarray that MUST end at the current index.
        for(int i = 1; i < nums.length; i++) {
        	maxEnding = Math.max(nums[i], maxEnding+nums[i]); //extend current subarray or start fresh with nums[i]?
        	max = Math.max(max, maxEnding);
        }
        return max;
    }
```

## LC 152 Maximum Product Subarray

```java
/**
 * Given an integer array nums, find a subarray that has the largest product, 
 * and return the product.
 * 
 * Input: nums = [2,3,-2,4]
   Output: 6
   Explanation: [2,3] has the largest product 6.

   Input: nums = [-2,3,-4]
   Output: 24
*/
public int maxProduct(int[] nums) {
        int maxEnding = nums[0];
        int minEnding = nums[0];
        int max = nums[0];
        
        for(int i = 1; i < nums.length; i++) {
        	if(nums[i] < 0) {
        		int temp = maxEnding;
        		maxEnding = minEnding;
        		minEnding = temp;
        	}
        	maxEnding = Math.max(nums[i], maxEnding*nums[i]);
        	minEnding = Math.min(nums[i], minEnding*nums[i]);
        	
        	max = Math.max(max, maxEnding);
        }
        
        return max;
    }	
```

## LC 88 Merge Sorted Array

```java
/**
    * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, 
    * and two integers m and n, representing the number of elements in nums1 and nums2 
    * respectively.
     *
     * The final sorted array should be stored inside nums1[]
     * 
     * Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
        Output: [1,2,2,3,5,6]
     */

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] res = new int[m+n];
        int index = 0, i = 0, j = 0;
        while(i < m && j < n){ //run till the shorter array
            if(nums1[i] < nums2[j]){
                res[index] = nums1[i];
                i++;
            }
            else{
                res[index] = nums2[j];
                j++;
            }
            index++;
        }

        while (i < m){ //remaining first array
            res[index] = nums1[i];
            i++;
            index++;
        }

        while (j < n){ //remaining second array
            res[index] = nums2[j];
            j++;
            index++;
        }
        for(int k = 0;k < m+n; k++)
            nums1[k] = res[k];
    }
```

## LC 283 Move Zeroes

```java
/**
Given an integer array nums, move all 0's to the end of it while maintaining the 
relative order of the non-zero elements. (in-place)

Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
*/

public void moveZeroes(int[] nums) {
        int j = 0;
        for(int i = 0;i < nums.length; i++){
            if(nums[i] != 0){
                nums[j] = nums[i];
                j++;
            }
        }
        //put remaining array to 0
        while(j < nums.length){
            nums[j] = 0;
            j++;
        }
    }
```

## LC 26 Remove Duplicates from Sorted Array

```java
/**
Given an integer array nums sorted in non-decreasing order, remove the duplicates 
in-place such that each unique element appears only once. The relative order of the 
elements should be kept the same.

Input: nums = [0,0,1,1,1,2,2,3,3,4]
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums 
being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
*/

public int removeDuplicates(int[] nums) {
		if(nums.length <=1 )
			return nums.length;
		int l = 1; //next position to write
		for(int r = 1; r < nums.length; r++) {
			if(nums[l-1] != nums[r]) { //l-1 is so counter intutive
				nums[l] = nums[r];
				l++;
			}
		}
		return l;
    }
```

## LC 27 Remove Element

```java
/**
 * Given an integer array nums and an integer val, remove all occurrences of val in 
 * nums in-place. The order of the elements may be changed. Then return the number of 
 * elements in nums which are not equal to val.
 * 
 * Input: nums = [3,2,2,3], val = 3
   Output: 2, nums = [2,2,_,_]

   Explanation:
   Increment pointer only on non similar elements, else stay as it is and over-write same elements
 * 
*/

public int removeElement(int[] nums, int val) {
		int l = 0;
		for(int i = 0; i < nums.length; i++) {
			if(nums[i] != val) {
				nums[l] = nums[i];
				l++;
			}
		}
		return l;
    }
```

## LC 977 Squares of a Sorted Array

```java
/**
 * Given an integer array nums sorted in non-decreasing order, return an array of 
 * the squares of each number sorted in non-decreasing order.
 * 
 * Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]

Explanation:
Absolute value of left and right elements are compared, 
and higher element is filled from last. 
 * 
*/

public int[] sortedSquares(int[] nums) {
    int[] squares = new int[nums.length];
    int l = 0, r = nums.length-1;
    int index = nums.length-1;
    while(l <= r){
        if(Math.abs(nums[l]) > Math.abs(nums[r])){
            squares[index] = nums[l]*nums[l];
            l++;
        }
        else{
            squares[index] = nums[r]*nums[r];
            r--;
        }
        index--;
        }
        return squares;
    }

```

## LC 15 3Sum

```java

/**
 * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] 
 * such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

Notice that the solution set must not contain duplicate triplets.

Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
Explanation: 
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
The distinct triplets are [-1,0,1] and [-1,-1,2].
Notice that the order of the output and the order of the triplets does not matter.

Explanation: 
This approach builds over 2 sum where input is sorted.  
Also, one must keep in mind of skipping duplicates
 * 
*/

public List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(nums);

    for(int i = 0;i < nums.length-2; i++){
        if(i > 0 && nums[i] == nums[i-1]) //skip duplicates
            continue;

        int left = i+1;
        int right = nums.length-1;

        while(left < right){
            int sum = nums[i] + nums[left] + nums[right];
            if(sum == 0){
                result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                
                while(left < right && nums[left] == nums[left+1]) //skip duplicates
                    left++;
                
                while(left < right && nums[right] == nums[right-1]) //skip diplicates
                    right--;
                
                left++;
                right--;
                }

            else if(sum < 0)
                left++;
                
            else
                right--;
            }
        }
        return result;
    }

```

## LC 11 Container With Most Water

```java
/**
 * You are given an integer array height of length n. There are n vertical lines drawn such 
 * that the two endpoints of the ith line are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container, such that the container 
contains the most water.

Return the maximum amount of water a container can store.

Input: height = [1,8,6,2,5,4,8,3,7]
Output: 49
Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, 
the max area of water (blue section) the container can contain is 49.
 * 
*/

public int maxArea(int[] height) {
    int l = 0, r = height.length-1;
    int maxwater = 0;
    while(l < r){
        int water = Math.min(height[l], height[r])*(r-l);
        maxwater = Math.max(maxwater, water);
        // move the smaller height, as it forms the smaller area
        // so at each move you are choosing the higher area
        if(height[l] <= height[r])
            l++;
        else
            r--;
    }
    return maxwater;
}
```

## Monotonic Stack and Prefix, LC 42 Trapping Rain Water

```java
/**
Given n non-negative integers representing an elevation map where the width of each bar is 1, 
compute how much water it can trap after raining.

Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6
Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. 
In this case, 6 units of rain water (blue section) are being trapped.

Explanation:
Here, we used the prefix suffix approach.
*/

//approach using prefix sum
public int trap(int[] height) {
    
    // build prefix array including the current element
    int[] lmax = new int[height.length];
    lmax[0] = height[0];
    for(int i = 1; i < height.length; i++)
        lmax[i] = Math.max(lmax[i-1],height[i]);

    // build suffix array including the current element
    int[] rmax = new int[height.length];
    rmax[height.length-1] = height[height.length-1];
    for(int i = height.length-2; i >= 0; i--)
        rmax[i] = Math.max(rmax[i-1],height[i]);

    int[] sum = 0;
    for(int i = 0;i < height.length; i++){
        // water at current level
        int water = Math.min(lmax[i],rmax[i]) - height[i];
        
        //ignore negative values
        if(water < 0)
            water = 0;

        sum += water;
        }
        return sum;
    }

//approach using monotonic stack
public int trap(int[] height) {
    int water = 0;
    Deque<Integer> stack = new ArrayDeque<>();
    for(int i = 0; i < height.length; i++) {
        while(!stack.isEmpty() && height[stack.peek()] < height[i]) {
        	int bottom = stack.pop();
        	if(stack.isEmpty())
        		break;
        	int left = stack.peek();
        	int width = i - left - 1;
        	int minHeight = Math.min(height[i], height[left]) - height[bottom];
        	water += width*minHeight;
        }
        stack.push(i);
    }
    return water;
}
```


## LC 75 Sort Colors

```java
/**
 * You are given an array nums with n objects colored red, white, or blue, sort them in-place 
 * so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

Input: nums = [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]

Explanation:
Here, used the hashmap approach, count number of 0,1,2 and then overwrite the existing array.
*/

public void sortColors(int[] nums) {
    int[] counts = new int[3];
    for(int num : nums)
        counts[num]++;

    int index = 0;
    for(int i = 0; i < 3; i++){
        for(int j = counts[i]; j > 0; j--){
            nums[index] = i;
            index++;
        }
    }
}
```

## LC 189 Rotate Array

```java
/**
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 * Input: nums = [1,2,3,4,5,6,7], k = 3
Output: [5,6,7,1,2,3,4]
Explanation:
rotate 1 steps to the right: [7,1,2,3,4,5,6]
rotate 2 steps to the right: [6,7,1,2,3,4,5]
rotate 3 steps to the right: [5,6,7,1,2,3,4]
 * 
*/
    //uses method of reversal without allocating extra space
    public void rotate(int[] nums, int k) {
        int len = nums.length;

        if (len == 0) return; //prevents arithmetic exception

        k %= len; //normalise k -> k%n

        reverse(nums, 0, len - 1); // reverse entire array
        reverse(nums, 0, k - 1); // reverse first k elements
        reverse(nums, k, len - 1); // reverse last n-k elements
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
```

## LC 169 Majority Element

```java
/**
 * Given an array nums of size n, return the majority element.
 * You may assume that the majority element always exists in the array. 
 * //this is primary condition for moore voting algorithm
 * 
 * Input: nums = [3,2,3]
Output: 3

//uses Boyer Moore voting algorithm : works on cancellation
//this could be solved using a hashmap, but it would store much unnecessary information
 * 
*/

public int majorityElement(int[] nums) {
    int tally = 0;
    int majority = -1;
    for(int num : nums) {
        if(tally == 0)
        	majority = num;

        if(majority != num)
        	tally--;
        else
        	tally++;
    }
    return majority;
}
```

## Difference arrays and prefix sum ,LC 1109 Corporate Flight Bookings

The difference array method is great for doing range queries, as we can save ourselves from doing
anything over and over again.

```java

/*
There are n flights that are labeled from 1 to n.

You are given an array of flight bookings bookings, where bookings[i] = [firsti, lasti, seatsi] 
represents a booking for flights firsti through lasti (inclusive) with seatsi seats reserved for 
each flight in the range.

Return an array answer of length n, where answer[i] is the total number of seats reserved for 
flight i.

Example 1:
Input: bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
Output: [10,55,45,25,25]
Explanation:
Flight labels:        1   2   3   4   5
Booking 1 reserved:  10  10
Booking 2 reserved:      20  20
Booking 3 reserved:      25  25  25  25
Total seats:         10  55  45  25  25
Hence, answer = [10,55,45,25,25]
**/

public int[] corpFlightBookings(int[][] bookings, int n) {

    int[] res = new int[n];

    for (int[] booking : bookings) {

        int start = booking[0] - 1;
        int end = booking[1] - 1;
        int seats = booking[2];

        res[start] += seats;

        if (end + 1 < n) {
            res[end + 1] -= seats;
        }
    }

    for (int i = 1; i < n; i++) {
        res[i] += res[i - 1]; //prefix sum including oneself
    }

    return res;
}
```

## Difference arrays LC 1094 Car Pooling

```java
/*
You are given the integer capacity and an array trips where trips[i] = [numPassengersi, fromi, toi] 
indicates that the ith trip has numPassengersi passengers and the locations to pick them up and drop 
them off are fromi and toi respectively. The locations are given as the number of kilometers due east
 from the car's initial location.

 Passengers are dropped off before new passengers are picked up at the same location. At every point 
 along the route, the total number of passengers in the car must not exceed capacity.

Return true if it is possible to pick up and drop off all passengers for all the given trips, or false 
otherwise.

Example 1: 
Input: trips = [[2,1,5],[3,3,7]], capacity = 4
Output: false
Explanation:
At kilometer 1, 2 passengers are picked up, so the car holds 2.
At kilometer 3, 3 more are picked up, so the car holds 5.
Since 5 > capacity = 4, the trips cannot all be completed.
**/

public boolean carPooling(int[][] trips, int capacity) {
	int lastStop = 0;
	for (int[] trip : trips) {
	    lastStop = Math.max(lastStop, trip[2]);
	}
	    
	int[] currSize = new int[lastStop + 1];
        
    for(int[] trip : trips) {
        int numPass = trip[0];
        int from = trip[1];
        int to = trip[2]; //and end of trip current passengers will de-board
        	
        currSize[from] += numPass;
        currSize[to] -= numPass;
    }
        
    int passengers = 0;
    for(int i = 0; i <= lastStop; i++) {
        passengers += currSize[i];
        //at any moment number of passengers in car should not exceed capacity
        if(passengers > capacity) 
        	return false;
    }
    return true;
}
```

## Difference arrays and rotate, LC 2381 Shifting Letters II

Especially check rotate(), and check floorMod() function

```java
/**
You are given a string s of lowercase English letters and a 2D integer array shifts where 
shifts[i] = [starti, endi, directioni]. For every i, shift the characters in s from the 
index starti to the index endi (inclusive) forward if directioni = 1, or shift the 
characters backward if directioni = 0.

Example 1:
Input: s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
Output: "ace"
Explanation: Firstly, shift the characters from index 0 to index 1 backward. Now s = "zac".
Secondly, shift the characters from index 1 to index 2 forward. Now s = "zbd".
Finally, shift the characters from index 0 to index 2 forward. Now s = "ace".
 * 
*/

public String shiftingLetters(String s, int[][] shifts) {
    int len = s.length();
	int[] combineShift = new int[len];
	for(int[] shift : shifts) {
        int start = shift[0];
        int end = shift[1];
        int dir = shift[2] == 0 ? -1 : 1;
        	
        combineShift[start] += dir;
        if(end+1 < len)
        	combineShift[end+1] -= dir;
    }
	
    for(int i = 1; i < len; i++)
		combineShift[i] += combineShift[i-1];
        
	StringBuilder sb = new StringBuilder();
	for(int i = 0; i < len; i++)
		sb.append(rotate(s.charAt(i),combineShift[i]));
		
	return sb.toString();
}
	
private static char rotate(char ch, int shift) {
	return (char)('a'+Math.floorMod((ch-'a'+shift),26));
}
```