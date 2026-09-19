import java.util.*;
public class SecondLargest {
    public static void main(String[]args)
    {
       int arr[]={3,5,3,2,1,44,67};
       int first=Integer.MIN_VALUE;
       int second=Integer.MIN_VALUE;
       for(int num:arr)
       {
           if(num>first)
           {
               second=first;
               first=num;
           }
           else if(num>second && num!=first)
           {
               second=num;
           }
       }
       System.out.println(second);
    }
}
