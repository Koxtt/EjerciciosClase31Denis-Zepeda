/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareadel31deniszepeda;

import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Tareadel31deniszepeda {


    
    public static void main(String[] args) {
        
    Scanner entry = new Scanner(System.in);
    
    int opc;
    int alt, ancho, alto, tipotrian;

        do {
            // Mostrar Menú Principal
            System.out.println(" menu de figuras");
            System.out.println("1) Dibujar un triangulo");
            System.out.println("2) Dibujar un rectangulo");
            System.out.println("3) Salir");
            System.out.print("Ingrese la opciom ");

            opc = entry.nextInt();

            switch (opc) {
                case 1:
                    // --- OPCIÓN 1: DIBUJAR TRIÁNGULO ---
                    System.out.print("\nIngrese la altura del triangulo: ");
                    alt = entry.nextInt();

                    // Sub-menú para el tipo de triángulo
                    System.out.println("\n--- TIPOS DE TRIANGULO ---");
                    System.out.println("1) Triángulo Izquierda ");
                    System.out.println("2) Triángulo Derecha ");
                    System.out.println("3) Triángulo Centrado ");
                    System.out.print("Seleccione un tipo (1-3): ");

                    tipotrian = entry.nextInt();

                    System.out.println("\n--- T riangulo Dibujado la altura: " + alt );

                    switch (tipotrian) {
                        case 1:
                            // Triángulo Izquierda
                            for (int i = 1; i <= alt; i++) {
                                for (int j = 1; j <= i; j++) {
                                    System.out.print("* ");
                                }
                                System.out.println();
                            }
                            break;
                        case 2:
                            // Triángulo Derecha
                            for (int i = 1; i <= alt; i++) {
                                // Imprimir espacios
                                for (int j = 1; j <= alt - i; j++) {
                                    System.out.print("  ");
                                }
                                // Imprimir asteriscos
                                for (int k = 1; k <= i; k++) {
                                    System.out.print("* ");
                                }
                                System.out.println();
                            }
                            break;
                        case 3:
                            // Triángulo Centrado
                            for (int i = 1; i <= alt; i++) {
                                // Imprimir espacios de indentación
                                for (int j = 1; j <= alt - i; j++) {
                                    System.out.print(" ");
                                }
                                // Imprimir asteriscos
                                for (int k = 1; k <= i; k++) {
                                    System.out.print("* ");
                                }
                                System.out.println();
                            }
                            break;
                        default:
                            System.out.println("Tipo de triangulo no válido.");
                    }
                    break;

                case 2:
                    // --- OPCIÓN 2: DIBUJAR RECTÁNGULO ---
                    System.out.print("Ingrese el ancho del rectangulo: ");
                    ancho = entry.nextInt();

                    System.out.print("Ingrese el alto del rectángulo: ");
                    alto = entry.nextInt();

                    System.out.println(" rectangulo Dibujado el ancho es: "+ ancho + " la altura es:  "+ alto );

                    // Bucle exterior para las FILAS (Alto)
                    for (int i = 0; i < alto; i++) {
                        // Bucle interior para las COLUMNAS (Ancho)
                        for (int j = 0; j < ancho; j++) {
                            System.out.print("* ");
                        }
                        System.out.println(); // Salto de línea
                    }
                    break;

                case 3:
                    // --- OPCIÓN 3: SALIR ---
                    System.out.println("Salir");
                    break;

                default:
                    System.out.println("opcion no valida. Intente de nuevo.");
            }

        } while (opc != 3);

        
    }
   
}

