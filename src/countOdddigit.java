import java.util.*;
public class countOdddigit {
    public static void main(String[] args)
    {
        int oddcount=0;
        int num=2743724;
        int lastdigit;
        while(num>0) {
            lastdigit = num % 10;
            if (lastdigit % 2 == 1) {
                oddcount++;

            }
            num = num / 10;
        }
            System.out.println(oddcount);

        }
    }

