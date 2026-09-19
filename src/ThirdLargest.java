import java.util.*;
public class ThirdLargest {
    public static void main(String[]args)
    {
        int arr[]={2,4,5,7,1,2,34};
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int third=Integer.MIN_VALUE;
        for(int num:arr)
        {
            if(num>first)
            {
                third=second;
                second=first;
                first=num;
            }
            else if(num>second && num!=first)
            {
                third=second;
                second=num;
            }
            else if(num>third && num!=second)
            {
                third=num;
            }
        }
        System.out.println(third);
    }
}
