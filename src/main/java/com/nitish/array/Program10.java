package com.nitish.array;

import java.util.Arrays;

public class Program10 {

    public static void merge(int[] arr,int low ,int mid,int high){
        int[] temp=new int[high-low+1];
        int left =low;
        int right = mid+1;
        int ind =0;
        while(left<=mid && right<=high) {
            if (arr[left] < arr[right]) {
                temp[ind++] = arr[left++];
            } else {
                temp[ind++] = arr[right++];
            }
        }

        while(left<=mid) {
            temp[ind++]=arr[left++];
        }
        while(right<=high) {
            temp[ind++]=arr[right++];
        }

        for(int i=0;i<temp.length;i++){
            arr[low+i]=temp[i];
        }
    }

    public static void mergeSort(int[] arr,int low,int high){
       if(low>=high) return;
       int mid= low+(high-low)/2;

       mergeSort(arr,low,mid);
       mergeSort(arr,mid+1,high);

       merge(arr,low,mid,high);
   }



    public static void main(String[] args) {
        int [] arr = new int[]{78,5,6,98,4111,85,98,};
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
