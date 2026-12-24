package com.nitish.array;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class Program5 {
    public static void removeDuplicate(int[]arr){
        int n =arr.length;
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int num:arr){
            set.add(num);
        }
        int[] result = new int[set.size()];
        int index = 0;

        for(int i: set){
            result[index++]= i;
        }

        System.out.println(Arrays.toString(result));

    }

    public static void main(String[] args) {
        removeDuplicate( new int[]{1,1,1,1,2,2,3,3,4,4,5,6});
    }
}
