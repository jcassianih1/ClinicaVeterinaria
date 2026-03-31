/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author MAYERLIN
 */
/**
 * Represents a medical doctor
 */
public class Veterinario
{

    private String Nombre;
    private String Especialidad;

    public Veterinario() {}

    public Veterinario(String Nombre, String Especialidad) {
        this.Nombre = Nombre;
        this.Especialidad = Especialidad;
    }

    public String getNombre() {
        return this.Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecialidad() {
        return this.Especialidad;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }
    
    public void  recetar(Medicamento m){
        System.out.println("El veterinario '" + getNombre()+ "' con especialidad en '"+getEspecialidad()+"'");  
        System.out.println("Le reseta el siguiente medicamento '"+ m.getNombre()+"', con la siguiente Dosis '"+ m.getDosis()+"'");
    }

    @Override
    public String toString() {
        return "Veterinario{" +
                "Nombre='" + Nombre + "'" +
                ", Especialidad='" + Especialidad + "'" +
                "}";
    }
}
