package dynamicProgramming;

import java.util.Arrays;

public class Fibonacci {

    public int getFibonacciMemo(int n){
        int[] storage = new int[n + 1];
        Arrays.fill(storage,-1);

        return getFibonacciMemo(n,storage);


    }

    public int getFibonacciMemo(int n, int[] storage){
        if(n == 0 || n == 1){
            storage[n] = n;
            return n;
        }

        if(storage[n] != -1){
            return storage[n];
        }

        storage[n] =  getFibonacciMemo(n - 1,storage) + getFibonacciMemo(n - 2,storage);
        return storage[n];

    }

    public int getFibonacciDp(int n){
        int[] storage = new int[n + 1];

        storage[0] = 0;
        storage[1] = 1;

        for(int i = 2; i <= n; i++){
            storage[i] = storage[i - 1] + storage[i - 2];

        }
        return storage[n];
     }


    public void main(String[] args){
        int n = 7;
        System.out.println(getFibonacciDp(n));

    }
}
