import java.util.*;
public class CountNoOfOddNumberInArray {
    public static void main(String[] args)
    {
        int count=0;
        int i;
        int arr[]={2,3,4,5,1,6,7};
        for(i=0;i<=arr.length-1;i++)
        {
            if(arr[i]%2==1)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}
