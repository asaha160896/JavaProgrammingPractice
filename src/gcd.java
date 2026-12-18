import java.util.*;
public class gcd {
    public static void main(String[]args)
    {
        int n1=20,n2=40,i;
        int gcd=1;
        for(i=1;i<=Math.min(n1,n2);i++)
        {
            if(n1%i==0 && n2%i==0)
            {
                gcd=i;
            }
        }
        System.out.println(gcd);
    }
}
