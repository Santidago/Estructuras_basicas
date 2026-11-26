import java.util.ArrayList;
import java.util.Scanner;

public class Altura {
    public static void main(String[] args) {
        ArrayList<Double> alturas = new ArrayList<>();
        System.out.println("Insierte la cantidad de alumnos");
        int alumnos= numeroAlumnos();
        double altura_media;
        System.out.println("Ingrese la altura de los "+alumnos+" alumnos");
        alturas=leerAlturas(alumnos,alturas);
        altura_media=calcularMedia(alturas);
        mostrarResultados(alturas,altura_media);
    }
    public  static int numeroAlumnos() {
        Scanner sc = new Scanner(System.in);
        int alumnos;
        alumnos = sc.nextInt();
        return alumnos;
    }
    public  static ArrayList<Double> leerAlturas(int alumnos ,ArrayList<Double> alturas ) {
        double altura;
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<alumnos;i++) {
            altura=sc.nextDouble();
            alturas.add(altura);
        }
        return alturas;
    }
    public  static double calcularMedia(ArrayList<Double> alturas) {
        double media=0;
        for (Double altura : alturas) {
            media = altura + media;
        }
        media=media/alturas.size();
        return media;
    }
    public static int calcularAlumnosAlturaSuperior(ArrayList<Double> alturas,double altura_media) {
        int alumnos=0;
        for (Double altura : alturas) {
            if (altura > altura_media) {
                alumnos++;
            }
        }
        return alumnos;
    }
    public static int calcularAlumnosAlturaInferior(ArrayList<Double> alturas,double altura_media){
        int alumnos=0;
        for (Double altura : alturas) {
            if (altura < altura_media) {
                alumnos++;
            }
        }
        return alumnos;
    }
    public static void mostrarResultados(ArrayList<Double> alturas,double altura_media) {
        System.out.println("Altura de los alumnos:");
        for (double altura : alturas) {
            System.out.print(altura+" ");
        }
        System.out.print("\n"+"cantidad de alumnos con altura superior a la media: ");
        int media=calcularAlumnosAlturaSuperior(alturas,altura_media);
        System.out.println(media);
        System.out.print("cantidad de alumnos con altura  inferior a la media: ");
        media=calcularAlumnosAlturaInferior(alturas,altura_media);
        System.out.println(media);
    }
}