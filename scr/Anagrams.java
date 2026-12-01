import java.io.*;
import java.util.*;
public class Anagrams {
    public static void main(String[] args) throws IOException {
        System.out.println(anagrams(5));
    }
    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }
    public static String anagrams(int a)throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/spanish-dict.txt"));
        String line;
        Map<String,ArrayList<String>> mapa = new HashMap<>();
        while ((line = reader.readLine())!=null) {
            String Clave = alphabetize(line);
            mapa.computeIfAbsent(Clave, k -> new ArrayList<>());
            mapa.get(Clave).add(line);
        }
        reader.close();
        String lista="";
        for (List<String> list : mapa.values()) {
            if (list.size()>=a){
                lista += list.size()+": "+list+System.lineSeparator();
            }
        }

        return lista;
    }
}
