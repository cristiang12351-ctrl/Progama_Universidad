package org.example;

public class Direccion {
    private String estado;
    private String ciudad;
    private String colonia;
    private int codigoPostal;

    public Direccion(String estado, String ciudad, String colonia, int codigoPostal) {
        this.estado = estado;
        this.ciudad = ciudad;
        this.colonia = colonia;
        this.codigoPostal = codigoPostal;
    }

    @Override
    public String toString() {
        return ":" +
                "estado='" + estado + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", colonia='" + colonia + '\'' +
                ", codigoPostal=" + codigoPostal +
                ':';
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getColonia() {
        return colonia;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }
}
