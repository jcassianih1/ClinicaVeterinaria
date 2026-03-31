/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clinicaveterinaria;

import java.util.ArrayList;
import modelos.Consulta;
import modelos.Mascota;
import modelos.Medicamento;
import modelos.Propietario;
import modelos.Veterinario;

/**
 *
 * @author MAYERLIN
 */
public class ClinicaVeterinaria {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
         //creamos las dos listas
        ArrayList<Propietario> listaPropietarios = new ArrayList<>();
        ArrayList<Consulta> listaConsulta = new ArrayList<>();
        //generamos al propietarios,veterinario y mascota
        Veterinario v1 = new Veterinario("Jesus", "General");
        Propietario p1 = new Propietario("Andres", "123232", "343224");
        Mascota  m1 = new Mascota("Leon", 5, "Hembra", "Akira", 12.12);
        //agregamos la mascota del propietario y la consulta con su medicamento
        p1.agregarMascota(m1);
        listaPropietarios.add(p1);
        Consulta c1 = new Consulta("1/12/2022", "Tos",  v1, m1);
        c1.agregarmedicamento("Ampolla", "10ml Inyectar cada 8 horas");
        listaConsulta.add(c1);
        //repetirmos procedimiento pero con un segundo objeto
        Veterinario v2 = new Veterinario("Andrea", "especialista");
        Propietario p2 = new Propietario("Camilo", "1232", "53444");
        Mascota m2 = new Mascota("Sapo", 9, "Macho", "max", 8.1);
        
        p2.agregarMascota(m2);
        listaPropietarios.add(p2);
        Consulta c2 = new Consulta("2/01/2020", "Vomito",  v2, m2);
        c2.agregarmedicamento("Suero", "5ml cada 12 horas y mantener en reposo");
        listaConsulta.add(c2);
        
        //mostramos las lista con un for ech
        System.out.println("Lista  de consultas");
        for(Consulta c : listaConsulta){
            System.out.println("-------------");
            System.out.println(c);
            System.out.println("-------------");
            System.out.println("Medicamento de consulta");
            c.recorrer();
            System.out.println("-------------");
        }
        
        System.out.println("Lista de Propietarios");
        for(Propietario p : listaPropietarios){
            System.out.println("-------------");
            System.out.println(p);
            System.out.println("-------------");
        }
        //Agregamos un medicamento extra
        System.out.println(">>> prueba de accion:");
        Medicamento medExtra = new Medicamento("Acetaminofen", "100ml cada 8 horas");
        v1.recetar(medExtra);
    }
}
