/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author alexis
 */
public class Libro {
    
    private String title;
    private String autor;
    private int year;

    public Libro(String title, String autor, int year) {
        this.title = title;
        this.autor = autor;
        this.year = year;
    }

    public Libro(String title, String autor) {
        this.title = title;
        this.autor = autor;
    }

    public Libro(String title) {
        this.title = title;
    }
    
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    
}
