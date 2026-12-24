package com.nitish.array;

public class Program6 {
    public static int largest(int[] arr){
        int big=arr[0];

        for(int i:arr){
            if(big<i) big=i;
        }
        return big;
    }

    public static void main(String[] args) {
        System.out.println(largest(new int[]{1,2,36,45,88,5}));
    }
}
