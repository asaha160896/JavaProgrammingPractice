import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyWord {
    public static void main(String[] args) {

        String str = "api ui api automation ui api";

        String[] words = str.split(" ");

        Map<String, Integer> map = new LinkedHashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println(map);
    }
}
