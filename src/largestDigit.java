import java.util.*;
public class largestDigit {
    public static void main(String[] args)
    {
       int num=983547291;
       int largest=0;
       int lastdigit;
       while(num>0)
       {
           lastdigit=num%10;
           if(lastdigit>largest)
           {
               largest=lastdigit;
           }
           num=num/10;
       }
       System.out.println(largest);
    }
}
