import java.util.*;
public class LargestElement {
    public static void main(String[]args)
    {
        int arr[]={3,2,5,6,7,8};
        int largest=Integer.MIN_VALUE;
        for(int num:arr)
        {
            if(num>largest)
            {
                largest=num;
            }
        }
        System.out.println(largest);
    }
}
