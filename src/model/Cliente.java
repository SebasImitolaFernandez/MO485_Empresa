/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

/**
 *
 * @author Natha
 */
public class Cliente extends Persona {

    private int idCliente;
    private Date fechaRegistro;
    private boolean vip;

    public Cliente(int idCliente, Date fechaRegistro, boolean vip, int idPersona, String nombre, String genero, int edad, String direccion) {
        super(idPersona, nombre, genero, edad, direccion);
        this.idCliente = idCliente;
        this.fechaRegistro = fechaRegistro;
        this.vip = vip;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isVip() {
        return vip;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    @Override
    public String toString() {
        return "Persona{" + "idPersona= " + super.getIdPersona() + ", nombre= " + nombre + ", genero= " + genero + ", edad= " + edad + ", direccion= " + direccion
                + "idCliente= " + getIdCliente() + "fechaRegistro= " + getFechaRegistro() + "Vip= " + vip + '}';
    }

}
