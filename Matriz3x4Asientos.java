/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz.pkg3x4.asientos;
import java.util.Scanner;

/**
 *
 * @author MARICIO
 */
public class Matriz3x4Asientos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] asientos = new int [3][4];
        System.out.print("Ingrese fila (0 a 2): ");
        int fila = entrada.nextInt();
        System.out.print("Ingrese columna de 0 a 3: ");
        int columna = entrada.nextInt();
        asientos[fila][columna] = 1;
        System.out.println("\n Estado de la sala: ");
        for (int i=0; i<3; i++){
            for (int j=0; j<4; j++){
                System.out.print(asientos[i][j]+ " ");
            }
            System.out.println();
        } 
    }
    
}
