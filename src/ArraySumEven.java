import java.util.*;
public class ArraySumEven {
    public static void main(String[]args)
    {
      int arr[]={3,2,4,6,8,1,0};
      int sum=0;
      for(int num:arr)
      {
          if(num%2==0)
          {
              sum=sum+num;
          }
      }
      System.out.println(sum);
    }
}
