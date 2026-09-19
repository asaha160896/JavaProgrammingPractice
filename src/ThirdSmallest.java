import java.util.*;
public class ThirdSmallest {
    public static void main(String[]args)
    {
      int arr[]={3,2,1,6,7,8,95};
      int first=Integer.MAX_VALUE;
      int second=Integer.MAX_VALUE;
      int third=Integer.MAX_VALUE;
      for(int num:arr)
      {
          if(num<first)
          {
              third=second;
              second=first;
              first=num;
          }
          else if(num<second && num!=first)
          {
              third=second;
              second=num;
          }
          else if(num<third && num!=second)
          {
              third=num;
          }
      }
      System.out.println(third);
    }
}
