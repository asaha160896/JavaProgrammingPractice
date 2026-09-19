import java.util.*;
public class ArraySumOdd {
    public static void main(String[]args)
    {
        int arr[]={2,4,3,1,5,6,8,9};
        int sum=0;
        for(int num:arr)
        {
            if(num%2!=0)
            {
                sum=sum+num;
            }
        }
        System.out.println(sum);
    }
}
