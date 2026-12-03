import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    public static void main(String[] args) {

    }
    public static int parejasDePendientes(int[] Pendientes) {
        Map<Integer,Integer> Parejas = new HashMap<>();
        int Pares=0;
        for (int pendiente : Pendientes) {
            Parejas.put(pendiente, Parejas.getOrDefault(pendiente , 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : Parejas.entrySet()) {
            if (entry.getValue() > 1) {
                Pares+=entry.getValue()/2;
            }
        }
        return Pares;
    }
}
