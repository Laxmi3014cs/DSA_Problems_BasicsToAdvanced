package com.arrays;


import java.util.Scanner;
/*
Given an array of N non-negative integers arr[ ] representing an elevation map where the width of each bar is 1, compute how much water it is able to trap after rain.
Note: The array elements represent the height of the bars.
Examples:
Input: arr[]   = {3, 0, 2, 0, 4}
Output: 7
Explanation: Structure is like below.
We can trap “3 units” of water between 3 and 2,
“1 unit” on top of bar 2 and “3 units” between 2 and 4.
 */
public class TrappingRainWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int res = trappingWater(arr,n);
        System.out.println(res);
    }

    private static int trappingWater(int[] arr, int n) {
        int[] left_max = new int[n];
        int[] right_max = new int[n];
        left_max[0] = arr[0];
        for(int i=1;i<n;i++){
            left_max[i] = Math.max(left_max[i-1], arr[i]);
        }
        right_max[n-1] = arr[n-1];
        for(int i=n-2;i>=0;i--){
            right_max[i] = Math.max(arr[i], right_max[i+1]);
        }
        int water =0;
//        System.out.println(Arrays.toString(left_max)+" "+Arrays.toString(right_max));
        for(int i=0;i<n;i++){
            water += (Math.min(left_max[i], right_max[i])- arr[i]);
        }
        return water;
    }
}
//Time Complexity O(N) and Auxiliary Space O(1)