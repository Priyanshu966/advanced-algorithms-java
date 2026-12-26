// Q.find minimum steps taken to reduce a no to one by using any of following operations :-
//subtract no by 1
//if its divisible by 2 , then we can divide it
//if its divisible by 3 , then we can divide it

package dynamicProgramming;

import java.util.Arrays;

public class MinimumStepsToReducedNumberToOne {

    public int reduce(int n){
        int[] storage = new int[n + 1];
        Arrays.fill(storage,-1);

        return reduce(n, storage);
    }

    public int reduce(int n,int[] storage){
        if(n == 1){
            storage[n] = 0;
            return storage[n];
        }

        if(storage[n] != -1){
            return storage[n];
        }

        int a = reduce(n - 1,storage);
        int minValue = a;

        if(n % 2 == 0){
            int b = reduce(n / 2,storage);
            minValue = Math.min(minValue,b);
        }
        if(n % 3 == 0){
            int c = reduce(n / 3,storage);
            minValue = Math.min(minValue,c);
        }

        storage[n] = 1 + minValue;

        return storage[n];

    }

    public void main(String[] args){
        int n = 5;
        System.out.println(reduce(n));
    }
}
