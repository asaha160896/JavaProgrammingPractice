import java.util.*;
public class CheckIfArraySortedInAscOrder {
    public static void main(String[] args)
    {
        int i;
        int arr[]={1,2,3,4,5};
        for(i=0;i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("Sorted");
    }
}
