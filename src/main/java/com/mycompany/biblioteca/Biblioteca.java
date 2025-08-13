/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.biblioteca;

/**
 *
 * @author alexis
 */
public class Biblioteca {

    public static void main(String[] args) {
        
        Libro principito= new Libro("principito","Antoine de Saunt",1994);
        LibrosBiblioteca itses = 
                new LibrosBiblioteca("itses-libreria", principito);
        Libro progra1 = 
                new Libro("Libro negro del programador","Rafael Gomexz",2014);
        
        itses.setLibro(progra1);
        
       
    }
}
