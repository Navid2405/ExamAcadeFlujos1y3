package co.edu.udec.examenesacademicos.domain.model;

import co.edu.udec.examenesacademicos.domain.valueobjects.*;


public class Alumno {

    private Long id_alumno;
    private nombre nombre;
    private apellido apellido;
    private nacimiento nacimiento;
    private telefono telefono;
    private email email;
    private String password;
    private String rol; // default "ALUMNO"

    public Alumno(Long id_alumno, nombre nombre, apellido apellido, nacimiento nacimiento, telefono telefono, email email, String password, String rol) {
        this.id_alumno = id_alumno;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacimiento = nacimiento;
        this.telefono = telefono;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }


    public Alumno(nombre nombre, apellido apellido, nacimiento nacimiento, telefono telefono, email email, String password) {
        this(null, nombre, apellido, nacimiento, telefono, email, password, "ALUMNO");
    }


    public Long getId_alumno() { return id_alumno; }
    public void setId_alumno(Long id_alumno) { this.id_alumno = id_alumno; }
    public nombre getNombre() { return nombre; }
    public void setNombre(nombre nombre) { this.nombre = nombre; }
    public apellido getApellido() { return apellido; }
    public void setApellido(apellido apellido) { this.apellido = apellido; }
    public nacimiento getNacimiento() { return nacimiento; }
    public void setNacimiento(nacimiento nacimiento) { this.nacimiento = nacimiento; }
    public telefono getTelefono() { return telefono; }
    public void setTelefono(telefono telefono) { this.telefono = telefono; }
    public email getEmail() { return email; }
    public void setEmail(email email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
