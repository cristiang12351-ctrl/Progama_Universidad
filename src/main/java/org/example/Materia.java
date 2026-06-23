package org.example;

import java.util.ArrayList;
import java.util.List;

public class Materia {
    private String nombreM;
    private Profesor profesor;


    @Override
    public String toString() {
        return "Materia{" +
                "nombreM='" + nombreM + '\'' +
                ", profesor=" + profesor +
                '}';
    }

    public String getNombreM() {
        return nombreM;
    }

    public void setNombreM(String nombreM) {
        this.nombreM = nombreM;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Materia(String nombreM, Profesor profesor) {
        this.nombreM = nombreM;
        this.profesor = profesor;
    }
}
