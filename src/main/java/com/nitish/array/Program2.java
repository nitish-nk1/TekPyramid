package com.nitish.array;

import java.util.Arrays;

public class Program2 {
    public static void leftRotateBy2place(int[] arr){
        int n= arr.length;
        int first= arr[0],second=arr[1];
        for(int i=0;i<arr.length-2;i++){
            arr[i]= arr[i+2];
        }
        arr[n-1]= second;
        arr[n-2]= first;
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        leftRotateBy2place(new int[]{1,2,3,4,5,6});

    }
}
