package com.proyectoiub.servicios;

import com.j256.ormlite.dao.Dao;
import com.proyectoiub.entidades.*;

public class Servicios {

    // --- CREAR ---
    public static Estudiante registrarEstudiante(Dao<Estudiante, Integer> dao,
            String id, String nom, String mail,
            String mat, Double prom) throws Exception {
        Estudiante est = new Estudiante();
        est.setIdentificacion(id);
        est.setNombre(nom);
        est.setEmail(mail);
        est.setMatricula(mat);
        est.setPromedio(prom);

        est.inscribirCurso(); // lógica

        dao.create(est);
        return est;
    }

    public static Profesor registrarProfesor(Dao<Profesor, Integer> dao,
            String id, String nom, String mail,
            String esp, Double sal) throws Exception {
        Profesor prof = new Profesor();
        prof.setIdentificacion(id);
        prof.setNombre(nom);
        prof.setEmail(mail);
        prof.setEspecialidad(esp);
        prof.setSalario(sal); 
        
    

        prof.dictarClase();

        dao.create(prof);
        return prof;
    }

    public static Curso registrarCurso(Dao<Curso, Integer> dao,
            String id, String nombre, int creditos, Aula aula, Profesor profesor) throws Exception {
        Curso curso = new Curso();
        curso.setIdCurso(id);
        curso.setNombreCurso(nombre);
        curso.setCreditos(creditos);
        curso.setAula(aula);
        curso.setProfesor(profesor);
        dao.create(curso);
        return curso;
    }

    public static Aula registrarAula(Dao<Aula, Integer> dao,
            int numero, int capacidad, String edificio) throws Exception {
        Aula aula = new Aula();
        aula.setNumero(numero);
        aula.setCapacidad(capacidad);
        aula.setEdificio(edificio);

        dao.create(aula);
        return aula;
    }

    public static Horario registrarHorario(Dao<Horario, Integer> dao,
            String dia, String hInicio, String hFin, Curso curso) throws Exception {
        Horario h = new Horario();
        h.setDia(dia);
        h.setHoraInicio(hInicio);
        h.setHoraFin(hFin);
        h.setCurso(curso);
                
        dao.create(h);
        return h;
    }
    
    public static EstudianteCurso registrarEstudianteCurso(Dao<EstudianteCurso, Integer> dao,
            Estudiante estudiante, Curso curso) throws Exception {
        EstudianteCurso estudianteCurso = new EstudianteCurso();
        estudianteCurso.setCurso(curso);
        estudianteCurso.setEstudiante(estudiante);
        dao.create(estudianteCurso);
        return estudianteCurso;
    }
}
