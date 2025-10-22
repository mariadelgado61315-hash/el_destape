package clases;

import java.util.ArrayList;

public class Caso {
    public static String numero;
    public Detective responsable;
    public static String nombreClave;
    public ArrayList<Sospechoso> sospechosos;
    public String descripcion;


    public Caso (String numero, Detective responsable, String nombreClave, ArrayList<Sospechoso> sospechosos, String descripcion) {
        this.numero = numero;
        this.responsable = responsable;
        this.nombreClave = nombreClave;
        this.sospechosos = sospechosos;
        this.descripcion = descripcion;
    }
    
    public static String getNumeroCaso() {
        return numero;
    }

    
    public static String getNombreClave() {
        return nombreClave;
    }
}