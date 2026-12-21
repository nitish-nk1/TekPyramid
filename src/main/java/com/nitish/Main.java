package com.nitish;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static boolean isArmstrong(int num) {

        int original = num;
        int digit = String.valueOf(num).length();
        int sum=0;

        while(num>0){
           int rem =  num%10;
           sum +=Math.pow(rem,digit);
           num/=10;
        }
        if(sum==original)
            return true;

        return false;
    }

    public static boolean isPerfectNumber(int num){
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0) sum+=i;

        }
        if(num == sum && num>0) return true;
        return false;
    }

    public static int sumOfDigit(int n){
        int sum=0;
        while(n>0){
            int rem=n%10;
            sum+=rem;
            n/=10;
        }
        return sum;
    }

    public static int countPunctuation(String s){

        String temp=".,!?;:'\"-()[]{}";
        int count=0;
        for(int i=0;i<s.length();i++){
            if(temp.indexOf(s.charAt(i))!=-1) count++;
        }
        return count;
    }

    public static int countVowels(String s){

        int count=0;
        for(int i=0;i<s.length();i++){
            char c = s.toLowerCase().charAt(i);

            if( c== 'a'|| c=='e' || c=='i' || c=='o'|| c=='u') count++;
        }
        return count;

    }

    public static void main(String[] args) {
        String str = "Hello! How are you? I'm fine.";

        System.out.println(isArmstrong(153));
        System.out.println(isPerfectNumber(6));
        System.out.println(sumOfDigit(123));
        System.out.println(countPunctuation(str));
        System.out.println(countVowels("Nitsh"));



    }
}