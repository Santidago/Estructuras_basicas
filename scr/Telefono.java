import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Telefono {
    public static void main(String[] args) {
        Map<String,String> contactos=new HashMap<>(Map.of("Samuel","6415785","Santiago","754136","Alejandro","12335894","Diego","5444016"));
        System.out.println("Inserte un contacto");
        Scanner sc=new Scanner(System.in);
        String pais=sc.nextLine();
        System.out.println("Numero del contacto: "+contactos.getOrDefault(pais,"No existe ese contacto"));

    }
}
