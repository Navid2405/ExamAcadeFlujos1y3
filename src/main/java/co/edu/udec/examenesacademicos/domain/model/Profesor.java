package co.edu.udec.examenesacademicos.domain.model;


import co.edu.udec.examenesacademicos.domain.valueobjects.apellido;
import co.edu.udec.examenesacademicos.domain.valueobjects.email;
import co.edu.udec.examenesacademicos.domain.valueobjects.nombre;
import co.edu.udec.examenesacademicos.domain.valueobjects.telefono;


public class Profesor {
    private int id_profesor;
    private nombre nombre;
    private apellido apellido;
    private email email;
    private telefono telefono;
    private int id_departamento;
    private String password;
    private String rol; // default "PROFESOR"

    public Profesor(int id_profesor, nombre nombre, apellido apellido, email email, telefono telefono, int id_departamento, String password, String rol) {
        this.id_profesor = id_profesor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.id_departamento = id_departamento;
        this.password = password;
        this.rol = rol;
    }


    public Profesor(nombre nombre, apellido apellido, email email, telefono telefono, int id_departamento, String password) {
        this(0, nombre, apellido, email, telefono, id_departamento, password, "PROFESOR");
    }


    public int getId_profesor() { return id_profesor; }
    public void setId_profesor(int id_profesor) { this.id_profesor = id_profesor; }
    public nombre getNombre() { return nombre; }
    public void setNombre(nombre nombre) { this.nombre = nombre; }
    public apellido getApellido() { return apellido; }
    public void setApellido(apellido apellido) { this.apellido = apellido; }
    public email getEmail() { return email; }
    public void setEmail(email email) { this.email = email; }
    public telefono getTelefono() { return telefono; }
    public void setTelefono(telefono telefono) { this.telefono = telefono; }
    public int getId_departamento() { return id_departamento; }
    public void setId_departamento(int id_departamento) { this.id_departamento = id_departamento; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}