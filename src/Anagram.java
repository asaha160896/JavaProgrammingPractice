import java.util.*;
public class Anagram {
    public static void main(String[]args)
    {
        String s1="Silent";
        String s2="Listen";
        char[]a1=s1.toLowerCase().toCharArray();
        char[]a2=s2.toLowerCase().toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1,a2))
        {
            System.out.println("It is an anagram");
        }
        else
        {
            System.out.println("Not an anagram");
        }
    }
}
