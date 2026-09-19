import java.util.*;
public class Fibonacci {
    public static void main(String[]args)
    {
       int a=0;
       int b=1;
       int c;
       System.out.println(a);
       System.out.println(b);
       int n=8;
       for(int i=3;i<=n;i++)
       {
           c=a+b;
           a=b;
           b=c;
           System.out.println(c);
       }
    }
}
