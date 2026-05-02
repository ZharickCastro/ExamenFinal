/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.proyectoiub.entidades;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import lombok.Data;

@Data
@DatabaseTable
public class Estudiante extends Persona {
    @DatabaseField
    private String matricula;
    
    @DatabaseField
    private Double promedio;

    public void inscribirCurso() {
        if (this.promedio != null && this.promedio >= 3.0) {
            System.out.println("Inscripción exitosa para: " + this.getNombre());
        } else {
            System.out.println("Promedio insuficiente");
        }
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }
    
}