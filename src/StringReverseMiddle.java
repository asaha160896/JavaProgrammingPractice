import java.util.*;
public class StringReverseMiddle {
    public static void main(String[]args)
    {
        String s="Switzerland";
        int len=s.length();
        int mid=len/2;
        String str1=s.substring(0,mid);
        String str2=new StringBuffer(s.substring(mid,len)).reverse().toString();
        System.out.println(str1+str2);
    }
}
