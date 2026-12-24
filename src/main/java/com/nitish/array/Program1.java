package com.nitish.array;

import java.util.*;

public class Program1 {

    public static void arrayFrequency(int[] arr){
        Map<Integer,Integer> map = new LinkedHashMap<>();

        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            System.out.println(entry.getKey()+" occures "+ entry.getValue()+" times");
        }
    }

    public static void main(String[] args) {
        arrayFrequency(new int[]{11,33,22,11,99,33,22,33,33,3,44});


    }

}
