/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;



/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int n = 1;
        int resultado;
        String reporte = "";
        
        while (n <= 10){
            resultado = n * (n + 1);
            n = n + 1;
            reporte = String.format("%s%d\n", reporte, resultado);
        }
        
        System.out.printf("%s", reporte);

    }
    
}
