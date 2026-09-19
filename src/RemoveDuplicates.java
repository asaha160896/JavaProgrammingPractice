import java.util.*;
public class RemoveDuplicates {
    public static void main(String[]args)
    {
        int arr[]={2,2,4,4,5,1,7,7,8,0};
        Set<Integer> set=new LinkedHashSet<Integer>();
        for(int num:arr)
        {
            set.add(num);
        }
        System.out.println(set);
    }
}
