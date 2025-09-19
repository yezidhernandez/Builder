/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yezid
 */
public class ProjectDirector {
    public Project createResearchProject(String titulo, String estudiante1, String estudiante2,
                                       String fecha, String director, String codirector1,
                                       String codirector2, String objetivoGeneral, 
                                       String[] objetivosEspecificos) {
        
        ResearchProjectBuilder builder = new ResearchProjectBuilder();
        builder.titulo(titulo)
               .estudiante1(estudiante1)
               .estudiante2(estudiante2)
               .fechaCreacion(fecha)
               .director(director)
               .codirector1(codirector1)
               .codirector2(codirector2)
               .objetivoGeneral(objetivoGeneral);
        
        for (String objetivo : objetivosEspecificos) {
            if (objetivo != null && !objetivo.trim().isEmpty()) {
                builder.objetivoEspecifico(objetivo);
            }
        }
        
        return builder.build();
    }

    public Project createProfessionalProject(String titulo, String estudiante1, String fecha,
                                           String director, String codirector1, String codirector2,
                                           String objetivoGeneral, String[] objetivosEspecificos) {
        
        ProfessionProjectBuilder builder = new ProfessionProjectBuilder();
        builder.titulo(titulo)
               .estudiante1(estudiante1)
               .fechaCreacion(fecha)
               .director(director)
               .codirector1(codirector1)
               .codirector2(codirector2)
               .objetivoGeneral(objetivoGeneral);
        
        for (String objetivo : objetivosEspecificos) {
            if (objetivo != null && !objetivo.trim().isEmpty()) {
                builder.objetivoEspecifico(objetivo);
            }
        }
        
        return builder.build();
    }

    public Project createCoterminalProject(String titulo, String estudiante1, String fecha,
                                         String director, String codirector1, String codirector2,
                                         String objetivoGeneral, String[] objetivosEspecificos) {
        
        CoterminalPlanProjectBuilder builder = new CoterminalPlanProjectBuilder();
        builder.titulo(titulo)
               .estudiante1(estudiante1)
               .fechaCreacion(fecha)
               .director(director)
               .codirector1(codirector1)
               .codirector2(codirector2)
               .objetivoGeneral(objetivoGeneral);
        
        for (String objetivo : objetivosEspecificos) {
            if (objetivo != null && !objetivo.trim().isEmpty()) {
                builder.objetivoEspecifico(objetivo);
            }
        }
        
        return builder.build();
    }
}
