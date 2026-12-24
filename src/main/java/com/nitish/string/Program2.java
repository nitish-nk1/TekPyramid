package com.nitish.string;

public class Program2 {

    public static int countVowels(String s){

        int count=0;
        for(int i=0;i<s.length();i++){
            char c = s.toLowerCase().charAt(i);

            if( c== 'a'|| c=='e' || c=='i' || c=='o'|| c=='u') count++;
        }
        return count;

    }

    public static void main(String[] args) {
        System.out.println(countVowels("NitIsh"));
    }
}
