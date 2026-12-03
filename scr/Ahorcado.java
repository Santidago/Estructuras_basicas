import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Ahorcado {
    public static void main(String[] args) {

    }
    public static int ahorcado(int Fallos, String Secreto, String Intentos) {
        String[] Correctos= Secreto.split("");
        Set<String> set= new HashSet<>(Arrays.asList(Correctos));
        ArrayList<String> Correct = new ArrayList<>(set);
        ArrayList<String> Intentados = new ArrayList<>();
        String[] Adivinar = Intentos.split("");
        int i=0,co=0;
        while(Intentados.size() < Fallos) {
            if (i>(Intentos.length()-1)){
                break;
            }
            if (Intentados.contains(Adivinar[i])) { continue;}
            else if (Correct.contains((Adivinar[i]))) {
                co++;
                Intentados.add(Adivinar[i]);
                if(co==Correct.size()) {
                    return 1;
                }
            } else {
                Intentados.add(Adivinar[i]);
            }
            i++;
        }
        if (i>(Intentos.length()-1)){
          return 3;
        }
        return 2;
    }
}
