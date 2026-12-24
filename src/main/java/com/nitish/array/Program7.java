package com.nitish.array;

public class Program7 {
    public static int slargest(int[] arr){
        int big=Integer.MIN_VALUE;
        int sbig=Integer.MIN_VALUE;
        for(int i: arr){
            if(big<i) {
                sbig = big;
                big=i;
            }
            else if(i<big && i>sbig) sbig=i;
        }
        return sbig;
    }
    public static void main(String[] args) {
        System.out.println(slargest(new int[]{1,5,8,6,4,9}));
    }
}
