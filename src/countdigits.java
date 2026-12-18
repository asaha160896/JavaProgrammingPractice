import java.util.*;
public class countdigits {
    public static void main(String[] args)
    {
        int count=0;
        int num=234198765;
        if(num==0)
        {
            System.out.println("1");
            return;
        }
        while(num>0)
        {
            num=num/10;
            count++;
        }
        System.out.println(count);
    }
}
