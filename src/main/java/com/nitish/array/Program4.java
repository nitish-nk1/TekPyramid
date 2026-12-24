package com.nitish.array;

import java.util.HashSet;

public class Program4 {
    public static void printDuplicate(int[] arr){
        int n= arr.length;
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();
        for(int num:arr) {
            if (!set.add(num)) {
                duplicate.add(num);
            }

        }
        for (int i : duplicate) {
            System.out.print(i+" ");
        }
    }

    public static void main(String[] args) {
//        printDuplicate(new int[]{1,2,3,11,1,1,1,55,55,55,66,55,88,2,1,});


    }
}
