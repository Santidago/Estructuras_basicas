import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Frequency {
    public static void main(String[] args) {

    }
    public static Map<String, Integer> frequency(String[] words) {
        Map<String, Integer> mapa = new HashMap<>();
        for (String word : words) {
            if (mapa.containsKey(word)) {
                mapa.put(word, mapa.get(word) + 1);
            }
            else {
                mapa.put(word, 1);
            }
        }
        return mapa;
    }
}
