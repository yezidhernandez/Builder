/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author yezid
 */
public interface ProjectBuilder {
    ProjectBuilder titulo(String titulo);
    ProjectBuilder estudiante1(String estudiante1);
    ProjectBuilder estudiante2(String estudiante2);
    ProjectBuilder fechaCreacion(String fechaCreacion);
    ProjectBuilder director(String director);
    ProjectBuilder codirector1(String codirector1);
    ProjectBuilder codirector2(String codirector2);
    ProjectBuilder objetivoGeneral(String objetivoGeneral);
    ProjectBuilder objetivoEspecifico(String objetivo);
    Project build();
}
