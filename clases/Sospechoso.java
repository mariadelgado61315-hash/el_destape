package clases;

import java.time.LocalDate;

public class Sospechoso {
    
    public String nombre;
    public String alias;
    public LocalDate fechaDeNacimiento;
    public String direccion;
    public String rutaFoto;
    public String descripcion;

    public Sospechoso (String nombre, String alias, LocalDate fechaDeNacimiento, String direccion, String rutaFoto, String descripcion) {
        this.nombre = nombre;
        this. alias = alias;
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.direccion = direccion;
        this.rutaFoto = rutaFoto;
        this.descripcion = descripcion;
    }
}