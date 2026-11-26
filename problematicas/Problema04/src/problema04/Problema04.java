/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

/**
 *
 * @author SALASC
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n = 1;
        int numerador = 1;
        int denominador = 1;
        int signo = 1;
        String tipoSigno = "-";
        String reporte = "1";
        
        while (n < 8){
            denominador = denominador + 2;
            reporte = String.format("%s %s %d/%d ",
                    reporte, tipoSigno, numerador, denominador);
            
            signo = signo + 1;
            if (signo % 2 == 0){
                tipoSigno = "+";
            } else {
                tipoSigno = "-";
            }
            n = n + 1;
            
        }
        System.out.printf("%s\n", reporte);
    }
    
}
