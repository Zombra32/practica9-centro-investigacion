/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author carlos
 */

public class Proyecto {
    private int idProyecto;
    private String nombreProyecto;
    private String estado;
    private int idDirector;

    public Proyecto() {
    }

    public Proyecto(int idProyecto, String nombreProyecto, String estado, int idDirector) {
        this.idProyecto = idProyecto;
        this.nombreProyecto = nombreProyecto;
        this.estado = estado;
        this.idDirector = idDirector;
    }

    public Proyecto(String nombreProyecto, String estado, int idDirector) {
        this.nombreProyecto = nombreProyecto;
        this.estado = estado;
        this.idDirector = idDirector;
    }

    public int getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(int idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdDirector() {
        return idDirector;
    }

    public void setIdDirector(int idDirector) {
        this.idDirector = idDirector;
    }

    @Override
    public String toString() {
        return "Proyecto{" +
                "idProyecto=" + idProyecto +
                ", nombreProyecto='" + nombreProyecto + '\'' +
                ", estado='" + estado + '\'' +
                ", idDirector=" + idDirector +
                '}';
    }
}
