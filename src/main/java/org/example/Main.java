package org.example;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //un sistema que me ayude aregistrar los grupos de una universidad
    //El cual me permita llevar las calificaciones de los alumnos de cada materia:
    //clase universidad--grupo--alumnos--materia--calificacion--profesor

    int opc;
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        Catalogo catalogo = new Catalogo();
        Universidad universidad = new Universidad();
//        Universidad universidad1 = new Universidad("Nombre",new Direccion("Coahulia","Torreon","La joya",2432));

//        Materia materia = new Materia();

        do {
            try{
                Universidad universidad1 = new Universidad("UTT",new Direccion("Coahulia","Torreon","La joya",2432));
                System.out.println("----Bienvenido a la Universidad"+ universidad1+"----");
                System.out.println("---Ingrese una opcion---");
                System.out.println("1-Ingrese un grupo");
                System.out.println("2-Ingrese un alumno");
                System.out.println("3-Ingrese una materia");
                System.out.println("4-Añadir un alumno a un grupo");
                System.out.println("5-Añadir un grupo a la Universidad");
                System.out.println("6.-Añadir materia a alumno");
                System.out.println("8-!--Salir--!");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                       /* System.out.println("Ingrese el cuatri:");
                        int cua = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese la seccion:");
                        String secc = sc.nextLine();
                        System.out.println("Ingrese el Turno:");
                        String tur = sc.nextLine();*/
                        Grupo g = new Grupo(3, "D", "vespertino");
                        Grupo gg = new Grupo(3,"b","matutino");
                        catalogo.agregarGrupo(g);
                        catalogo.agregarGrupo(gg);
                        System.out.println("Grupo creado");

                        break;
                        case 2:
                     /*   System.out.println("Ingrese el nombre:");
                        String nom = sc.nextLine();
                        System.out.println("Ingrese el Apellido paterno:");
                        String ap = sc.nextLine();
                        System.out.println("Ingrese el Apellido msterno:");
                        String am = sc.nextLine();
                        System.out.println("Ingrese la matricula:");
                        int mat = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el telefono:");
                        int tel = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el correo:");
                        String corr = sc.nextLine();
                        System.out.println("Ingrese el genero");
                        String gen = sc.nextLine();
                      */
                        Alumno alumno = new Alumno("Cristian","Guerrero","Gurrola",2542019,63252,"cristian@gmail.com","m");
                        Alumno alumno2 = new Alumno("Pepe","Guerrero","Gurrola",2542019,63252,"cristian@gmail.com","m");
                        catalogo.agregarAlumno(alumno);
                        catalogo.agregarAlumno(alumno2);
                        System.out.println("Alumno creado");
                        break;
                    case 3:
//                        System.out.println("Ingrese el nombre de la materia");
//                        String ma = sc.nextLine();
//                        System.out.println("----Docente----");
//                        System.out.println("Ingrese el nombre del Docente");
//                        String doc = sc.nextLine();
//                        System.out.println("Ingrese el apellido Paterno del docemte");
//                        String ap_docente = sc.nextLine();
//                        System.out.println("Ingrese el apellido Materno del docente");
//                        String am_docente = sc.nextLine();
                        Materia materias = new Materia("POO", new Profesor("Franciosco", "Garzia", "Farrero"));
                        Materia materias2 = new Materia("POO", new Profesor("Eduardo", "Garzia", "Farrero"));
                        catalogo.agregarMateria(materias);
                        catalogo.agregarMateria(materias2);
                        System.out.println("Materia creada");
                        break;
                    case 4:
                        if (catalogo.grupo.size()>0){
                            catalogo.indice();
                            System.out.println("Que grupo quiere?");
                               int grupoSeleccionado = sc.nextInt();
                            if (grupoSeleccionado > 0 && grupoSeleccionado <= catalogo.grupo.size()) {
                                Grupo grupoElegido = catalogo.grupo.get(grupoSeleccionado - 1);
                                universidad.agre(grupoElegido);
                                universidad.indic();
                                System.out.println("Grupo añadido");
                            }else {
                                System.out.println("Grupo no encontrado");
                            }

                        }else {
                            System.out.println("No hay grupos");
                        }
                        break;
                    case 5:
                            catalogo.numAlumnos();
                            System.out.println("Que alumno elige");
                            int sec = sc.nextInt();
                            Alumno alumno1 = catalogo.al.get(sec-1);
                            System.out.println("Grupos de la universidad");
                            universidad.indic();
                            System.out.println("A que grupo quiere agregar el alumno seleccionado");
                            int se = sc.nextInt();
                            universidad.grupos.get(se -1).agre(alumno1);
                        break;
                    case 6:
                        catalogo.numMateria();
                        System.out.println("Que materia quiere seleccionar");
                        int matt = sc.nextInt();
                        Materia materia1 = catalogo.mat.get(matt-1);
                        System.out.println("Alumnos de la universidad");
                        System.out.println("Grupos de universidad");
                        universidad.indic();
                        System.out.println("A que grupo quiere que valla el alumno con su materia");
                        int aq = sc.nextInt();
                        universidad.grupos.get(aq -1).indi();
                        System.out.println("Que alumno elige");
                        int el = sc.nextInt();
                        universidad.grupos.get(aq -1).al.get(el -1).agregarMateria(materia1);

                        break;
                    case 8:
                        System.out.println("Saliendo.....");
                        break;
                    case 12:
                        System.out.println("Grupos en catalogo"+catalogo.grupo.size());
                        System.out.println("Alumnos en catalogos"+catalogo.al.size());
                        System.out.println("Grupos en universidad"+universidad.grupos.size());
//                        System.out.println("Alumnos en grupos"+grupo.al.size());
//                        System.out.println("Materia de alumnos"+ alumnoo.ma.size());

                }
             }catch (Exception e){
                System.out.println("Ingrese solo numeros");
                sc.nextLine();
                opcion=-1;
            }
    }while(opcion != 8);

    }
}
