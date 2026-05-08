/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana07Tarea;

/**
 *
 * @author Kendrick
 */
public class Libros {

    private String titulo;
    private String autor;
    private String fechaLanzamiento;

    public Libros() {
    }

    public Libros(String titulo, String autor, String fechaLanzamiento) {
        this.titulo = titulo;
        this.autor = autor;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(String fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo + "\tAutor: " + autor + "\tLanzamiento: " + fechaLanzamiento;
    }

}
