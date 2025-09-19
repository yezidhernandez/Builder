/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author yezid
 */

import modelo.Project;
import modelo.ProjectDirector;

public class Main {
    public static void main(String[] args) {
        ProjectDirector director = new ProjectDirector();
        
        System.out.println("=== PROYECTO DE INVESTIGACION ===");
        Project researchProject = director.createResearchProject(
            "Estudio de Algoritmos de Machine Learning",
            "Rigoberto Uran",
            "Pedro Pascal",
            "15/10/2025",
            "Dra. Sofia Rodriguez",
            "Dr. Carlos Mendoza",
            "",
            "Investigar y desarrollar nuevos algoritmos de ML",
            new String[]{
                "Analizar el estado del arte",
                "Desarrollar prototipos",
                "Evaluar resultados",
                "Publicar hallazgos"
            }
        );
        System.out.println(researchProject.toString());

        System.out.println("=== PRACTICA PROFESIONAL ===");
        Project professionalProject = director.createProfessionalProject(
            "Sistema de Gestion Academica",
            "Pedro Sanchez",
            "20/11/2025",
            "Ing. Laura Torres",
            "",
            "",
            "Desarrollar un sistema web para gestion academica",
            new String[]{
                "Definir requisitos del sistema",
                "Diseniar la arquitectura",
                "Implementar modulos principales",
                "Realizar pruebas de calidad"
            }
        );
        System.out.println(professionalProject.toString());

        System.out.println("=== PLAN COTERMINAL ===");
        Project coterminalProject = director.createCoterminalProject(
            "Analisis de Big Data en Educacion",
            "Sofia Vergara",
            "05/12/2025",
            "Dr. Roberto Silva",
            "Mg. Patricia Acosta",
            "",
            "Analizar datasets educativos usando tecnicas de big data",
            new String[]{
                "Recolectar datos educativos",
                "Preprocesar y limpiar datos",
                "Aplicar algoritmos de analisis",
                "Generar visualizaciones"
            }
        );
        System.out.println(coterminalProject.toString());
        
        // Test de validación (debe fallar)
        try {
            System.out.println("=== TEST DE VALIDACION (DEBE FALLAR) ===");
            Project invalidProject = director.createProfessionalProject(
                "Proyecto Invalido",
                "Estudiante Uno",
                "01/01/2025",  // fecha
                "Dr. Test",
                "",
                "",
                "Objetivo general",
                new String[]{"Objetivo 1"}
            );
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
}
    }
}