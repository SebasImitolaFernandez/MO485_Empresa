/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Natha
 */
public class Empleado extends Persona {

    private int idEmpleado;
    private double sueldo;

    public Empleado(int idEmpleado, double sueldo, int idPersona, String nombre, String genero, int edad, String direccion) {
        super(idPersona, nombre, genero, edad, direccion);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Persona{" + "idPersona=" + super.idPersona + ", nombre=" + nombre + ", genero=" + genero + ", edad=" + edad + ", direccion=" + direccion
                + "idEmpleado=" + getIdEmpleado() + "sueldo=" + getSueldo() + '}';
    }

}
