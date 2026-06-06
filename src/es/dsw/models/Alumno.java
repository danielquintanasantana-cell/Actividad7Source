package es.dsw.models;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Alumno {

    private String nombre;
    private String apellido1;
    private String apellido2;
    private Date fechaNacimiento; // Asumimos que usa una fecha interna

    public Alumno(String nombre, String apellido1, String apellido2, String dni) {
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
    }

    public String getNombre() {
        return nombre;
    }
}