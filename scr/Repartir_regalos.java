import java.util.ArrayList;
import java.util.Scanner;

public class Repartir_regalos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int portal,posicion,distancia,remove;
        ArrayList<Integer> portales=new ArrayList<>();
        ArrayList<Integer> orden=new ArrayList<>();
        System.out.print("Introduce el portal donde empieza Noel: ");
        portal=sc.nextInt();
        portales.add(portal);
        System.out.print("\n"+"Introduce donde tiene que entregar Noel(numero negativo para terminar): ");
        do {
            portal = sc.nextInt();
            portales.add(portal);
        }while (portal>-1);
        portales.removeLast();
        posicion=portales.getFirst();
        portales.removeFirst();
        do {
            int record_distancia=999999999,record_numero=-1;
            for (int por:portales){
                distancia=posicion-por;
                if (distancia<0){
                    distancia=-distancia;
                }
                if (distancia<=record_distancia){
                    if(por>record_numero||distancia<record_distancia) {
                        record_numero = por;
                    }
                    record_distancia=distancia;
                }
            }
            orden.add(record_numero);
            posicion=record_numero;
            remove=portales.indexOf(record_numero);
            portales.remove(remove);
        }while(!(portales.isEmpty()));
        System.out.println("\n"+orden);
    }
}