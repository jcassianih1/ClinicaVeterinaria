/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author MAYERLIN
 */
public class Medicamento
{

    private String Nombre;
    private String Dosis;

    public Medicamento() {}

    public Medicamento(String Nombre, String Dosis) {
        this.Nombre = Nombre;
        this.Dosis = Dosis;
    }

    public String getNombre() {
        return this.Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getDosis() {
        return this.Dosis;
    }

    public void setDosis(String Dosis) {
        this.Dosis = Dosis;
    }

    @Override
    public String toString() {
        return "Medicamento{" +
                "Nombre='" + Nombre + "'" +
                ", Dosis='" + Dosis + "'" +
                "}";
    }
}
