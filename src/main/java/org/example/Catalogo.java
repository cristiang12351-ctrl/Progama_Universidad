package org.example;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
   List<Grupo> grupo = new ArrayList<>();
   List<Alumno> al = new ArrayList<>();
   List<Materia> mat = new ArrayList<>();
   public void agregarGrupo(Grupo g) {
      grupo.add(g);
   }
   public void agregarAlumno(Alumno alumno){
      al.add(alumno);
   }
   public void agregarMateria(Materia materia){
      mat.add(materia);
   }
   public void indice(){
      int con = 1;
      for (Grupo g: grupo){
         System.out.println(con+ "," + g);
         con++;
      }
   }
   public void numAlumnos(){
      int conta = 1;
      for (Alumno aa: al){
         System.out.println(conta+" , "+aa);
         conta++;
      }
   }
   public void numMateria(){
      int contad = 1;
      for (Materia aa: mat){
         System.out.println(contad+" , "+aa);
         contad++;
      }
   }

}
