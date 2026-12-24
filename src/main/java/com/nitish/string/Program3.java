package com.nitish.string;

public class Program3 {

    public static int countConsonants(String s){

        int count=0;
        for(int i=0;i<s.length();i++){
            char c = s.toLowerCase().charAt(i);

            if(c>='a' && c<='z'){
                if( c == 'a'|| c=='e' || c=='i' || c=='o'|| c=='u'){}
                else count++;
            }
        }
        return count;

    }

    public static void main(String[] args) {
        String str = "NitishKumar";
        System.out.println(countConsonants(str));
    }
}
