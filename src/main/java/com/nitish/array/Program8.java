package com.nitish.array;

public class Program8 {

    public static int thirdLargest(int[] arr){
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int third= Integer.MIN_VALUE;
        for(int i: arr){
            if(first<i) {
                third=second;
                second = first;
                first=i;
            }
            else if(i>second && i!=first) {
                third = second;
                second = i;
            }
            else if(i>third && i!=second && i!= first) third=i;
        }
        return third;
    }
    public static void main(String[] args) {
        System.out.println(thirdLargest(new int[]{1,5,9,77,8,9,6}));
    }

    }


