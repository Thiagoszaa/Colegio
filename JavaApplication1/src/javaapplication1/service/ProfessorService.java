/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.service;
import java.util.ArrayList;
import java.util.List;
import javaapplication1.model.Professor;

/**
 *
 * @author thiag
 */
public class ProfessorService {
    private final List<Professor> professores = new ArrayList<>();
    private int proximoCodigo = 1;
    
    public void cadastrar(Professor professor){
        professor.setCódigo(proximoCodigo++);
        professores.add(professor);
    }
    
    public void editar(Professor editado){
        for (int i = 0 ; i < professores.size() ; i++ ) {
             if (professores.get(i).getCódigo() == editado.getCódigo()) {
                professores.set(i, editado);
                return;
            }
    
    }
    
    }
    
     public void excluir(int codigo) {
        professores.removeIf(a -> a.getCódigo() == codigo);
    }

    public List<Professor> listar() {
        return new ArrayList<>(professores);
    }

    public Professor buscar(int codigo) {
        for (Professor a : professores) {
            if (a.getCódigo() == codigo) {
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

    public boolean cpfExiste(String cpf, int codigoAtual) {
        for (Professor a : professores) {
            if (a.getCpf().equals(cpf) && a.getCódigo() != codigoAtual) {
                return true;
            }
        }
        return false;
    }
    
    
    
}
