package com.nitish.string;

public class Program1 {

    public static int countPunctuation(String s){

        String temp=".,!?;:'\"-()[]{}";
        int count=0;
        for(int i=0;i<s.length();i++){
            if(temp.indexOf(s.charAt(i))!=-1) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "Hello! How are you? I'm fine.";
        System.out.println(countPunctuation(str));
    }
}
