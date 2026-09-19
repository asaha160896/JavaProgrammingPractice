import java.util.*;
public class PrimeNumber {
    public static void main(String[]args)
    {
        int i;
        int num=13;
        boolean flag=false;
        for(i=2;i<=num/2;i++)
        {
            if(num%i==0)
            {
                flag=true;
                break;
            }
        }
        if(flag)
        {
            System.out.println("It is not a prime number");
        }
        else
        {
            System.out.println("It is a prime number");
        }
    }
}
