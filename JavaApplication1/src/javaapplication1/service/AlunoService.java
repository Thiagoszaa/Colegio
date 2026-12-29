/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.service;
import java.util.ArrayList;
import java.util.List;
import javaapplication1.model.Aluno;

/**
 *
 * @author thiag
 */
public class AlunoService {

    private final List<Aluno> alunos = new ArrayList<>();
    private int proximaMatricula = 1;

    public void cadastrar(Aluno aluno) {
        aluno.setMatricula(proximaMatricula++);
        alunos.add(aluno);
    }

    public void editar(Aluno editado) {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getMatricula() == editado.getMatricula()) {
                alunos.set(i, editado);
                return;
            }
        }
    }

    public void excluir(int matricula) {
        alunos.removeIf(a -> a.getMatricula() == matricula);
    }

    public List<Aluno> listar() {
        return new ArrayList<>(alunos);
    }

    public Aluno buscar(int matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula() == matricula) {
                return a;
            }
        }
        return null;
    }

    public boolean cpfValido(String cpf) {
        return cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}|\\d{11}");
    }

    public String formatarCpf(String cpf) {
        return cpf.replaceAll("^(\\d{3})(\\d{3})(\\d{3})(\\d{2})$", "$1.$2.$3-$4");
    }

    public boolean cpfExiste(String cpf, int matriculaAtual) {
        for (Aluno a : alunos) {
            if (a.getCpf().equals(cpf) && a.getMatricula() != matriculaAtual) {
                return true;
            }
        }
        return false;
    }
}