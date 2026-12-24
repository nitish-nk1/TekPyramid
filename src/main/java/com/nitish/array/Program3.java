package com.nitish.array;

import java.util.Arrays;

public class Program3 {
    public static void rightRotateBy2Place(int[] arr){
        int n= arr.length;
        int last = arr[n-1];
        int slast= arr[n-2];

        for(int i=n-1;i>=2;i--){
            arr[i]=arr[i-2];
        }
        arr[0]=slast;
        arr[1]=last;
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
//        rightRotateBy2Place(new int[]{1,2,3,4,5});

    }
}
