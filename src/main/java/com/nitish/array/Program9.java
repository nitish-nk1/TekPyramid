package com.nitish.array;

import com.nitish.Main;

import java.util.Arrays;

public class Program9 {
    public static void swap(int[] arr,int a, int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]= temp;
    }
    public static void bubbleSort(int[] arr){
    int n = arr.length;
        for(int i=n-1;i>0;i--){
            boolean flag=true;
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    swap(arr,j,j+1);
                    flag=false;
                }
            }
            if(flag) break;
        }
        System.out.println(Arrays.toString(arr));

    }

    public static void main(String[] args) {
        bubbleSort(new int[]{45,2,88,99,1,3,6});

    }
}
