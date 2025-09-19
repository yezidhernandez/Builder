/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yezid
 */
public class ProfessionProjectBuilder implements ProjectBuilder{
    private Project.Builder builder = new Project.Builder();
    private String estudiante2Temporal;

    public ProfessionProjectBuilder() {
        builder.modalidad("Practica Profesional");
    }

    @Override
    public ProjectBuilder titulo(String titulo) {
        builder.titulo(titulo);
        return this;
    }

    @Override
    public ProjectBuilder estudiante1(String estudiante1) {
        builder.estudiante1(estudiante1);
        return this;
    }

    @Override
    public ProjectBuilder estudiante2(String estudiante2) {
        this.estudiante2Temporal = estudiante2;
        return this;
    }

    @Override
    public ProjectBuilder fechaCreacion(String fechaCreacion) {
        builder.fechaCreacion(fechaCreacion);
        return this;
    }

    @Override
    public ProjectBuilder director(String director) {
        builder.director(director);
        return this;
    }

    @Override
    public ProjectBuilder codirector1(String codirector1) {
        builder.codirector1(codirector1);
        return this;
    }

    @Override
    public ProjectBuilder codirector2(String codirector2) {
        builder.codirector2(codirector2);
        return this;
    }

    @Override
    public ProjectBuilder objetivoGeneral(String objetivoGeneral) {
        builder.objetivoGeneral(objetivoGeneral);
        return this;
    }

    @Override
    public ProjectBuilder objetivoEspecifico(String objetivo) {
        builder.objetivoEspecifico(objetivo);
        return this;
    }

    @Override
    public Project build() {
        if (estudiante2Temporal != null && !estudiante2Temporal.trim().isEmpty()) {
            throw new IllegalStateException("La modalidad Practica Profesional solo permite un estudiante");
        }
        return builder.build();
    }
}
