/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package verificacanzoni;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ficarra.gabriele
 */
public class Punti {
    
    public void calcolaPunteggioMedio(List<String[]> dati){
        int puteggioMedio = 0;
        for(int i = 0; i < dati.size(); i++){
            puteggioMedio += (Integer.parseInt(dati.get(3)[3])/dati.size());
        }
        System.out.println(puteggioMedio);
    }
    
    /*
    public int Maggiore(List<String[]> dati){
        ArrayList<int[]> controllati = new ArrayList<>();
        int count;
        for(int i = 0; i < dati.size(); i++){
            String x = dati.get(i)[1];
            if(!controllati.contains(x)){
                if(dati.get(i)[3].compareTo(8) >= 0){
                    
                }
            }
        }
    }*/
}
