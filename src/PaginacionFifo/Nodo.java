/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PaginacionFifo;

/**
 *
 * @author 
 */
public class Nodo {
   Nodo sig;
    char dato;
    long ultAcceso;  // Variable para guardar el tiempo de último acceso
    
    Nodo(char x, Nodo enlace) {
        sig = enlace;
        dato = x;
        ultAcceso = 0;  // Inicializamos en cero
    }

}
