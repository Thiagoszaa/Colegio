/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package javaapplication1.model;

/**
 *
 * @author thiag
 */
public enum Turma {
    PRIMEIRO_A("1º A"),
    PRIMEIRO_B("1º B"),
    SEGUNDO_A("2º A"),
    SEGUNDO_B("2º B"),
    TERCEIRO_A("3º A");    
    
    private final String descricao;
    
    Turma (String descricao){
        this.descricao = descricao;
    } 
    
    @Override
    public String toString() {
        return descricao;
    }
}
