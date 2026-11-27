import java.sql.Array;
import java.util.*;

public class TelefonoII {
    public static void main(String[] args) {
        HashMap<String, List<String>> contactos=new HashMap<>(Map.of(
                "Samuel",new ArrayList<>(List.of("448918","47781103")),
                "Santiago", new ArrayList<>(List.of("477821","177799","2228763")),
                 "Alejandro",new ArrayList<>(List.of("477821","177799","2228763"))
        ));
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese el numero del contacto: ");
        String contacto=sc.nextLine();
        if (contactos.containsKey(contacto)){
            System.out.print("Los numero del contacto son: ");
            for (int i=0 ;i< contactos.get(contacto).size();i++) {
                System.out.print(contactos.get(contacto).get(i)+" ");
            }
        }else {
            System.out.println("No existe ese contacto");
        }
    }
}
