//You are climbing a staircase. It takes n steps to reach the top.
//
//Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

/*
Example 1:

Input: n = 2
Output: 2
Explanation: There are two ways to climb to the top.
1. 1 step + 1 step
2. 2 steps

Example 2:

Input: n = 3
Output: 3
Explanation: There are three ways to climb to the top.
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step

 */



package dynamicProgramming;

import java.util.Scanner;

public class ClimbingStairs {

    public int climbStairsTd(int n){
        int[] storage = new int[n + 1];

        return climbStairsTd(n,storage);

    }

    public int climbStairsTd(int n,int[] storage) {
        if(n == 1 || n == 0){
            storage[n] = 1;
            return 1;
        }

        if(storage[n] != 0){
            return storage[n];
        }

        int a = climbStairsTd(n - 1,storage);
        int b = climbStairsTd(n - 2,storage);


        storage[n] = a + b;
        return storage[n];

    }

    public int climsStairsBu(int n){
        int[] storage = new int[n + 1];
        storage[0] = 1;
        storage[1] = 1;

        for(int i = 2; i <= n; i++){
            storage[i] = storage[i - 1] + storage[i - 2];
        }

        return storage[n];
    }

    public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(climbStairsTd(n));
        System.out.println(climsStairsBu(n));
    }


}
