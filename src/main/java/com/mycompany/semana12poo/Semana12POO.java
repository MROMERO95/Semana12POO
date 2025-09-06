/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana12poo;

/**
 *
 * @author LENOVO
 */
public class Semana12POO {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Registrar usuarios
        biblioteca.registrarUsuario(new Usuario("U1", "Wilfrido Avila"));
        biblioteca.registrarUsuario(new Usuario("U2", "Jefferson Moran"));
        biblioteca.registrarUsuario(new Usuario("U3", "Mariana Sanchez"));

        // Añadir libros
        biblioteca.añadirLibro(new Libro("ISBN-001", "Clean Code", "Robert C. Martin", "Software"));
        biblioteca.añadirLibro(new Libro("ISBN-002", "Effective Java", "Joshua Bloch", "Java"));
        biblioteca.añadirLibro(new Libro("ISBN-003", "POO", "Steven F. Lott", "Python"));
        
        // Prestar libros
        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");
        biblioteca.prestarLibro("U3", "ISBN-003");

        // Listar libros prestados de Wilfrido
        System.out.println("Libros prestados por Wilfrido Avila: " + biblioteca.listarPrestados("U1"));
        
        // Listar libros prestados de Jefferson
        System.out.println("Libros prestados por Jefferson Moran: " + biblioteca.listarPrestados("U2"));
        
         // Listar libros prestados de Jefferson
        System.out.println("Libros prestados por Mariana Sanchez: " + biblioteca.listarPrestados("U3"));

        // Devolver libro
        biblioteca.devolverLibro("U1", "ISBN-001");
        
        // Devolver libro
        biblioteca.devolverLibro("U3", "ISBN-003");

        // Buscar por autor
        System.out.println("Libros de Bloch: " + biblioteca.buscarPorAutor("Bloch"));
        
       // 🔎 Buscar por título
        System.out.println("Libros que contienen 'POO': " + biblioteca.buscarPorTitulo("POO"));

        // Buscar por categoría
        System.out.println("Libros de Software: " + biblioteca.buscarPorCategoria("Software"));
    }
}
