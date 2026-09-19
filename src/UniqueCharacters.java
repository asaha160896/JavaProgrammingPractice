import javax.swing.text.StyleConstants;
import java.util.*;
public class UniqueCharacters {
    public static void main(String[]args)
    {
        String str="Automation Classes";
        str=str.replace(" ","").toLowerCase();
        Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
        for(char c:str.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            if(entry.getValue()==1)
            {
                System.out.println(entry.getKey()+" "+entry.getValue());
            }
        }
    }
}
