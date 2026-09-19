import java.util.*;
public class Palindrome {
    public static void main(String[]args)
    {
        String s="Madam";
        String rev="";
        for(int i=s.length()-1;i>=0;i--) {
            rev = rev + s.charAt(i);
        }
            if(rev.toLowerCase().equals(s.toLowerCase()))
            {
                System.out.println("It is a palindrome");
            }
            else {
                System.out.println("It is not a palindrome");
            }
        }
    }

