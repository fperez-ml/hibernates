/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesoadatos.hibernatesbasico.model;

/**
 *
 * @author fperez
 */
public class Alumno {

    private int id;
    private String nombre;
    private String apellidos;
    private String correoElectronico;

    public Alumno() {
    }

    public Alumno(String nombre, String apellidos, String correoElectronico) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    @Override
    public String toString(){
        String result = "";
        
        result = String.format("%s %s - Correo Electronico: %s", this.nombre, this.apellidos, this.correoElectronico);
        
        return result;
    }



}
