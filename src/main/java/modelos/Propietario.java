/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;

/**
 *
 * @author MAYERLIN
 */
/**
 * Represents a hospital patient
 */
public class Propietario
{

    private String NombreCompleto;
    private String DocumentoIdentidad;
    private String telefono;
    private ArrayList<Mascota> Mascotas;

    public Propietario() {}

    public Propietario(String NombreCompleto, String DocumentoIdentidad, String telefono ) {
        this.NombreCompleto = NombreCompleto;
        this.DocumentoIdentidad = DocumentoIdentidad;
        this.telefono = telefono;
        this.Mascotas = new ArrayList<>();
    }

    public String getNombreCompleto() {
        return this.NombreCompleto;
    }

    public void setNombreCompleto(String NombreCompleto) {
        this.NombreCompleto = NombreCompleto;
    }

    public String getDocumentoIdentidad() {
        return this.DocumentoIdentidad;
    }

    public void setDocumentoIdentidad(String DocumentoIdentidad) {
        this.DocumentoIdentidad = DocumentoIdentidad;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Mascota> getMascotas() {
        return Mascotas;
    }

    public void setMascotas(ArrayList<Mascota> Mascotas) {
        this.Mascotas = Mascotas;
    }

    @Override
    public String toString() {
        return "Propietario{" + "NombreCompleto=" + NombreCompleto + ", DocumentoIdentidad=" + DocumentoIdentidad + ", telefono=" + telefono + ", Mascotas=" + Mascotas + '}';
    }


   
    
    public void agregarMascota(Mascota m){
        Mascotas.add(m);
    }
}
