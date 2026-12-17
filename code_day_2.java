//1. Count message characters

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String s="Meet me at 8!";
      int lc=0;
      int dc=0;
      int wc=0;
      int c=0;
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch==' '){
          wc++;
        }
        else if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
          lc++;
        }
        else if(ch>='0' && ch<='9'){
          dc++;          
        }
        else{
          c++;          
        }        
      }
      System.out.println("Letter: "+lc);
        System.out.println("digit: "+ dc);
        System.out.println("whitespace: "+wc);
        System.out.println("punctuation: "+c);
    }
}

//2. Normalize spaces

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String s="  Hello   team!   Meet   at 5  ";
      s=s.trim().replaceAll("\\s+"," ");
      System.out.println(s);
    }
}

//3. Find a substring in a message

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String message="Please send the report today";
      String search="report";
      if(message.contains(search)){
        System.out.println(message.indexOf(search)+1);
      }
      else{
        System.out.print(-1);
      }
    }
}
//4. Find the first non-repeating character
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {
                System.out.println(ch);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No non-repeating character");
        }
    }
}

//6. Check for a palindrome phrase

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();
      s=s.trim().replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int left=0;
        int right=s.length()-1;
        
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                  System.out.println("Not a Palindrome");
                  
            }
            left++;
            right--;
        }
        System.out.println("Palindrome");
    }
}

//7. Encode repeated characters
public class Main {
    public static void main(String[] args) {
        String s = "aaabbcdddd";
        String result = "";
        int count = 1;
        for (int i = 0; i < s.length(); i++) {
            if (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++;
            } else {
                result += s.charAt(i);
                result += count;
                count = 1;
            }
        }
        System.out.println(result);
    }
}

//8. Censor blocked words

public class Main {
    public static void main(String[] args) {

        String s = "Deal now, deal later!";
        String block = "deal";

        String[] words = s.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {

            String word = words[i];
            String check = word.replaceAll("[^a-zA-Z]", "");

            if (check.equalsIgnoreCase(block)) {
                word = word.replace(check, "[CENSORED]");
            }

            result = result + word + " ";
        }

        System.out.println(result.trim());
    }
}


//10. Find the longest substring with no repeated characters

public class Main {
    public static void main(String[] args) {
        String s = "abcaefbb";
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            String temp = "";
            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);
                if (temp.indexOf(ch) != -1) {
                    break;
                }
                temp = temp + ch;
            }
            if (temp.length() > result.length()) {
                result = temp;
            }
        }
        System.out.println(result);
        System.out.println("Length: " + result.length());
    }
}
