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
 * Scheduled medical appointment
 */
public class Mascota extends Animal
{

    private String Nombre;
    private String Raza;
    private double Peso;


    public Mascota(String Especie, int Edadmeses, String Nombre, String Raza, double Peso) {
        super(Especie, Edadmeses);
        this.Nombre = Nombre;
        this.Raza = Raza;
        this.Peso = Peso;
    }

    public String getNombre() {
        return this.Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getRaza() {
        return this.Raza;
    }

    public void setRaza(String Raza) {
        this.Raza = Raza;
    }

    public double getPeso() {
        return this.Peso;
    }

    public void setPeso(double Peso) {
        this.Peso = Peso;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "Nombre='" + Nombre + "'" +
                ", Raza='" + Raza + "'" +
                ", Peso=" + Peso +
                "}";
    }
}
