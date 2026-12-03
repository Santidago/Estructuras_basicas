import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.HashMap;
import java.util.Map;

public class CountCountries {
    public static void main(String[] args) throws IOException {
        System.out.println("Hay "+countCountries().get("Spain")+" alumnos de España");
    }
    public static Map<String,Integer> countCountries() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line;
        String[] col;
        Map<String,Integer> Paises=new HashMap<>();
        while ((line = reader.readLine())!=null) {
            col=line.split(",");
            Paises.put(col[6], Paises.getOrDefault(col[6] , 0) + 1);
        }
        reader.close();
        return Paises;
    }
}
