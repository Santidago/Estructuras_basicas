import java.util.HashMap;
import java.util.Map;

public class Sorteo {
    public static void main(String[] args) {
        String[] ganadores = {"00004", "03847", "39804"};
        System.out.println(terminaciones(ganadores));
    }
    public static   Map<Integer, Integer> terminaciones(String[] ganadores){
        Map<Integer, Integer> Repeticiones = new HashMap<>();
        for (String ganador : ganadores) {
            Integer k1 = Integer.valueOf(ganador.substring(ganador.length()-1));
            Repeticiones.computeIfAbsent(k1, k -> 0);
            Repeticiones.put(k1, Repeticiones.getOrDefault(k1, 0) + 1);
        }
        return Repeticiones;
    }
}
