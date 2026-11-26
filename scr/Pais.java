import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Pais {
    public static void main(String[] args) {
        Map<String,String> mapa=new HashMap<>(Map.of("España","Madrid","Francia","Paris","Alemania","Berlin","Reino Unido","Londres"));
        System.out.println("Inserte un Pais");
        Scanner sc=new Scanner(System.in);
        String pais=sc.nextLine();
        System.out.println(mapa.getOrDefault(pais,"No existe ese país"));
    }
}