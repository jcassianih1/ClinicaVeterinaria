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
public class Consulta
{

    private String Fechahora;
    private String MotivoConsulta;
    private Veterinario VeterinarioAsignado;
    private ArrayList<Medicamento> Medicamentos;
    private Mascota mascota;

    public Consulta(String Fechahora, String MotivoConsulta, Veterinario VeterinarioAsignado, Mascota mascota) {
        this.Fechahora = Fechahora;
        this.MotivoConsulta = MotivoConsulta;
        this.VeterinarioAsignado = VeterinarioAsignado;
        this.Medicamentos = new ArrayList();
        this.mascota = mascota;
    }

    public String getFechahora() {
        return this.Fechahora;
    }

    public void setFechahora(String Fechahora) {
        this.Fechahora = Fechahora;
    }

    public String getMotivoConsulta() {
        return this.MotivoConsulta;
    }

    public void setMotivoConsulta(String MotivoConsulta) {
        this.MotivoConsulta = MotivoConsulta;
    }

    public Veterinario getVeterinarioAsignado() {
        return this.VeterinarioAsignado;
    }

    public void setVeterinarioAsignado(Veterinario VeterinarioAsignado) {
        this.VeterinarioAsignado = VeterinarioAsignado;
    }

    public ArrayList<Medicamento> getMedicamentos() {
        return Medicamentos;
    }

    public void setMedicamentos(ArrayList<Medicamento> Medicamentos) {
        this.Medicamentos = Medicamentos;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public void agregarmedicamento(String nombre, String dosis ){
        Medicamento nuevoMedicamento = new Medicamento(nombre, dosis);
        Medicamentos.add(nuevoMedicamento);
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "Fechahora='" + Fechahora + "'" +
                ", MotivoConsulta='" + MotivoConsulta + "'" +
                ", VeterinarioAsignado=" + VeterinarioAsignado +
                "Paciente: " + mascota.getNombre() + "}";
    }
    
    public void recorrer(){
        for(Medicamento m : Medicamentos ){
            System.out.println("=Nombre : " + m.getNombre() + " =Dosis : " + m.getDosis());
        }
    }
}
