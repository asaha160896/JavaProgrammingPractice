import java.util.*;
public class OddNumberArray {
    public static void main(String[]args){
        int arr[]={4,3,6,7,1,8,9};
        int i;
        for(i=0;i<=arr.length-1;i++)
        {
            if(arr[i]%2!=0)
            {
                System.out.println(arr[i]);
            }
        }

    }
}
