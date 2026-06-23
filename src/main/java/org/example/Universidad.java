package org.example;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private Direccion direccion;
    List<Grupo> grupos= new ArrayList<>();

    public Universidad(String nombre, Direccion direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public Universidad() {
    }

    public void agre (Grupo grupo){
        grupos.add(grupo);
//
    }
    public void indic(){
        int con = 1;
        for (Grupo g: grupos){
            System.out.println(con+ "," + g);
            con++;
        }
    }

    @Override
    public String toString() {
        return ":" +
                "nombre='" + nombre + '\'' +
                ", direccion=" + direccion +
                ':';
    }

    public void setGrupos(List<Grupo> grupos) {
        this.grupos = grupos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public void grupos(Grupo grupoSeleccionado) {
    }
}