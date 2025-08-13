/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author alexis
 */
public class LibrosBiblioteca {
    private String library;//nombre de la biblioteca
    private Libro[] libro = new Libro[10];//array uni 10 
    public static int COUNT;
    
    // int [] libro = new int [10]
    public LibrosBiblioteca(String library) {
        this.library = library;
    }

    public LibrosBiblioteca(String library, Libro libro) {
        this.library = library;
        this.libro[0] = libro;
        COUNT=+1; 
    }
    

    public String getLibrary() {
        return library;
    }

    public void setLibrary(String library) {
        this.library = library;
    }
      //posicion

    public Libro getLibro(int index) {
        return libro[index];
    }
    //a la siguiente posicion
    public void setLibro(Libro libro) {
        this.libro[COUNT]=libro;
        COUNT=+1; 
    }
    

    
    
    
    
}
