import java.util.*;
public class SecondSmallest {
    public static void main(String[]args)
    {
        int arr[]={3,4,2,1,8,7,6};
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for(int num:arr)
        {
            if(num<first)
            {
                second=first;
                first=num;
            }
            else if(num<second && num!=first)
            {
                second=num;
            }
        }
        System.out.println(second);
    }
}
