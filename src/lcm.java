import java.util.*;
public class lcm {
    public static void main(String[] args)
    {
        int n1=4,n2=12;
        int lcm=Math.max(n1,n2);
        while(lcm%n1!=0 || lcm%n2!=0)
        {
            lcm++;
        }
        System.out.println(lcm);
    }
}
