import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Botin {
    public static void main(String[] args) {
        int Pandilla =2;
        int[] Botin = {10, 20, 50, 200, 500};
        System.out.println(repartir(Pandilla, Botin));

    }
    public static Map<Integer, ArrayList<Integer>> repartir(int Miembros,int[] Billetes){
        Map<Integer,ArrayList<Integer>> Reparto = new HashMap<>();
        int miembros = 0;
        for (int billete : Billetes) {
            Reparto.computeIfAbsent(miembros, k -> new ArrayList<>());
            Reparto.get(miembros).add(billete);
            if (miembros < Miembros-1) {
                miembros++;
            }else{
                miembros = 0;
            }
        }
        return  Reparto;
    }
}
