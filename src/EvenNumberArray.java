import java.util.*;
public class EvenNumberArray {
    public static void main(String []args)
    {
       int arr[]={4,5,3,2,1,6,7,9};
       int i;
       for(i=0;i<=arr.length-1;i++)
       {
           if(arr[i]%2==0)
           {
               System.out.println(arr[i]);
           }
       }
    }
}
