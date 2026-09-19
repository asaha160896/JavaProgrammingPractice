import java.util.*;
public class SmallestElement {
    public static void main(String[]args)
    {
      int arr[]={4,6,7,9,43,23};
      int smallest=Integer.MAX_VALUE;
      for(int num:arr)
      {
          if(num<smallest)
          {
              smallest=num;
          }
      }
      System.out.println(smallest);
    }
}
