/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author MAYERLIN
 */
public class Animal
{

    private String Especie;
    private int Edadmeses;

    public Animal(String Especie, int Edadmeses) {
        this.Especie = Especie;
        this.Edadmeses = Edadmeses;
    }

    public String getEspecie() {
        return this.Especie;
    }

    public void setEspecie(String Especie) {
        this.Especie = Especie;
    }

    public int getEdadmeses() {
        return this.Edadmeses;
    }

    public void setEdadmeses(int Edadmeses) {
        this.Edadmeses = Edadmeses;
    }


    @Override
    public String toString() {
        return "Animal{" +
                "Especie='" + Especie + "'" +
                ", Edadmeses=" + Edadmeses +
                "}";
    }
}
