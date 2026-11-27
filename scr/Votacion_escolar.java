import java.util.*;
import java.util.stream.Collectors;

public class Votacion_escolar {
    public static void main(String[] args) {
        ArrayList<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        Map<String, Integer> frecuencias = new HashMap<>();
        votos.replaceAll(voto ->voto=voto.toLowerCase().trim() );
        Collections.sort(votos);
        for (String voto : votos) {
            frecuencias.merge(voto, 1, Integer::sum);
        }
        Map<String, Integer> ordenadoPorValor = frecuencias.entrySet()
                .stream()
                .sorted(Map.Entry.<String,Integer>comparingByValue().reversed()) // usa .reversed() para descendente
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
        List<Integer> lista = new ArrayList<>(frecuencias.values());
        int Victory =Collections.max(lista);
        for (Map.Entry<String, Integer> entry : ordenadoPorValor.entrySet()) {
            if (entry.getValue() == Victory) {
                System.out.println("Ganador = "+ entry.getKey() + " => " + entry.getValue());
            }else {
                System.out.println(entry.getKey() + " => " + entry.getValue());
            }
        }
    }
}