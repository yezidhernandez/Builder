/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author yezid
 */
public class Project {
    private final String titulo;
    private final String modalidad;
    private final String estudiante1;
    private final String estudiante2;
    private final String fechaCreacion;
    private final String director;
    private final String codirector1;
    private final String codirector2;
    private final String objetivoGeneral;
    private final List<String> objetivosEspecificos;

    private Project(Builder builder) {
        this.titulo = builder.titulo;
        this.modalidad = builder.modalidad;
        this.estudiante1 = builder.estudiante1;
        this.estudiante2 = builder.estudiante2;
        this.fechaCreacion = builder.fechaCreacion;
        this.director = builder.director;
        this.codirector1 = builder.codirector1;
        this.codirector2 = builder.codirector2;
        this.objetivoGeneral = builder.objetivoGeneral;
        this.objetivosEspecificos = Collections.unmodifiableList(builder.objetivosEspecificos);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getModalidad() { return modalidad; }
    public String getEstudiante1() { return estudiante1; }
    public String getEstudiante2() { return estudiante2; }
    public String getFechaCreacion() { return fechaCreacion; }
    public String getDirector() { return director; }
    public String getCodirector1() { return codirector1; }
    public String getCodirector2() { return codirector2; }
    public String getObjetivoGeneral() { return objetivoGeneral; }
    public List<String> getObjetivosEspecificos() { return objetivosEspecificos; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("**********PROYECTO DE GRADO**********\n")
          .append("Titulo: ").append(titulo).append("\n")
          .append("Modalidad: ").append(modalidad).append("\n")
          .append("Estudiante 1: ").append(estudiante1).append("\n");
        
        if (estudiante2 != null && !estudiante2.isEmpty()) {
            sb.append("Estudiante 2: ").append(estudiante2).append("\n");
        }
        
        sb.append("Fecha de creacion: ").append(fechaCreacion).append("\n")
          .append("Director: ").append(director).append("\n");
        
        if (codirector1 != null && !codirector1.isEmpty()) {
            sb.append("Codirector 1: ").append(codirector1).append("\n");
        }
        if (codirector2 != null && !codirector2.isEmpty()) {
            sb.append("Codirector 2: ").append(codirector2).append("\n");
        }
        
        sb.append("Objetivo General: ").append(objetivoGeneral).append("\n")
          .append("Objetivos Especificos: ").append(objetivosEspecificos).append("\n");
        
        return sb.toString();
    }

    // Builder interno
    public static class Builder {
        private String titulo = "";
        private String modalidad = "";
        private String estudiante1 = "";
        private String estudiante2 = "";
        private String fechaCreacion = "";
        private String director = "";
        private String codirector1 = "";
        private String codirector2 = "";
        private String objetivoGeneral = "";
        private List<String> objetivosEspecificos = new ArrayList<>();

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }

        public Builder modalidad(String modalidad) {
            this.modalidad = modalidad;
            return this;
        }

        public Builder estudiante1(String estudiante1) {
            this.estudiante1 = estudiante1;
            return this;
        }

        public Builder estudiante2(String estudiante2) {
            this.estudiante2 = estudiante2;
            return this;
        }

        public Builder fechaCreacion(String fechaCreacion) {
            this.fechaCreacion = fechaCreacion;
            return this;
        }

        public Builder director(String director) {
            this.director = director;
            return this;
        }

        public Builder codirector1(String codirector1) {
            this.codirector1 = codirector1;
            return this;
        }

        public Builder codirector2(String codirector2) {
            this.codirector2 = codirector2;
            return this;
        }

        public Builder objetivoGeneral(String objetivoGeneral) {
            this.objetivoGeneral = objetivoGeneral;
            return this;
        }

        public Builder objetivoEspecifico(String objetivo) {
            if (objetivosEspecificos.size() < 4) {
                this.objetivosEspecificos.add(objetivo);
            } else {
                System.out.println("Advertencia: Maximo 4 objetivos específicos permitidos");
            }
            return this;
        }

        public Project build() {
            if (director == null || director.trim().isEmpty()) {
                throw new IllegalStateException("El director es obligatorio");
            }
            if (objetivosEspecificos.size() > 4) {
                throw new IllegalStateException("Maximo 4 objetivos específicos permitidos");
            }
            return new Project(this);
        }
    }
}
