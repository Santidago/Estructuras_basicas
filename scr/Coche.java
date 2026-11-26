import java.util.ArrayList;
import java.util.Scanner;

public class Coche {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String marca=" ";
        ArrayList<String> coches = new ArrayList<>();
        System.out.println("Introduce la marca que desea insertar(No escriba nada cuando termina)");
        do {
            marca = sc.nextLine();
            coches.add(marca);
        }while (!(marca ==""));
        coches.removeLast();
        for(String coche : coches) {
            System.out.println(coche);
        }
    }
}
