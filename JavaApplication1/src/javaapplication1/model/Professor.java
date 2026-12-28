/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.model;

/**
 *
 * @author thiag
 */
public class Professor {
    private int Código;
    private String nome;
    private String cpf;
    private String telefone;
    private Turma turma;
    
        public Professor() {
        }

    public Professor(int Código, String nome, String cpf, String telefone, Turma turma) {
        this.Código = Código;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.turma = turma;
    }

    
    
    public int getCódigo() {
        return Código;
    }

    public void setCódigo(int Código) {
        this.Código = Código;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }
    
    
}
