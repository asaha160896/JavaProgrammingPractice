import java.util.*;
public class FindDivisors {
    public static void main(String[] args)
    {
        int i,n=14;
        List<Integer> list=new ArrayList<Integer>();
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                list.add(i);
            }
        }
        System.out.println(list);
    }
}
