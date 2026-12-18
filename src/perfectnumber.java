import java.util.*;
public class perfectnumber {
    public static void main(String[] args)
    {
     int sum=0;
     int i,n=28;
     for(i=1;i<=n-1;i++)
     {
         if(n%i==0)
         {
             sum=sum+i;
         }
     }
     if(sum==n)
     {
         System.out.println("it is a perfect number");
     }
     else {
         System.out.println("Not a perfect number");
     }
    }
}
