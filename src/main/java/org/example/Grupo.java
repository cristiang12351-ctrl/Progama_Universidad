package org.example;

import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private int cuatri;
    private String seccion;
    private String turno;
    List<Alumno> al= new ArrayList<>();
    public Grupo(int cuatri, String seccion, String turno) {
        this.cuatri = cuatri;
        this.seccion = seccion;
        this.turno = turno;
    }


    public void agre (Alumno alumno){
        al.add(alumno);
    }
    public void indi(){
        int con = 1;
        for (Alumno g: al){
            System.out.println(con+ "," + g);
            con++;
        }
    }
    @Override
    public String toString() {
        return "Grupo{" +
                "cuatri=" + cuatri +
                ", seccion='" + seccion + '\'' +
                ", turno='" + turno + '\'' +
                '}';
    }

    public int getCuatri() {
        return cuatri;
    }

    public void setCuatri(int cuatri) {
        this.cuatri = cuatri;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
}
