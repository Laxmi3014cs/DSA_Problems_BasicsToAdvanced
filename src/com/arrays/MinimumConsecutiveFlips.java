package com.arrays;

import java.util.Scanner;
/*
Given a binary array, we need to convert this array into an array that either contains all 1s or all 0s.  We need to do it using the minimum number of group flips.
Input : arr[] = {1, 1, 0, 0, 0, 1}
Output :  From 2 to 4
Explanation : We have two choices, we make all 0s or do all 1s.  We need to do two group flips to make all elements 0 and one group flip to make all elements 1.  Since making all elements 1 takes the least group flips, we do this.

Input : arr[] = {1, 0, 0, 0, 1, 0, 0, 1, 0, 1}
Output :
From 1 to 3
From 5 to 6
From 8 to 8
 */
public class MinimumConsecutiveFlips {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
         minFlips(arr,n);

    }

    private static void minFlips(int[] arr, int n) {
        for(int i=1;i<n;i++){
            if(arr[i] != arr[i-1]){
                if(arr[i] != arr[0]){
                    System.out.print("from "+(i));
                }else {
                    System.out.println(" to "+(i-1));
                }
            }
        }
        if(arr[0] != arr[n-1]){
            System.out.println(" to "+(n-1));
        }
    }
}
//Time Complexity O(N) and Auxiliary Space O(1)