/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package verificacanzoni;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ficarra.gabriele
 */
public class VerificaCanzoni {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        FileManager f = new FileManager();
        List<String[]> dati = new ArrayList<>();
        
        Punti p = new Punti();
        p.calcolaPunteggioMedio(dati);
    }
    
}
