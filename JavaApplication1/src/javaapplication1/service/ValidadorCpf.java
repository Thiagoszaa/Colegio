/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.service;

/**
 *
 * @author thiag
 */
public class ValidadorCpf {

    private ValidadorCpf() {
        
    }

    public static boolean valido(String cpf) {
        
        if (!cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}|\\d{11}")) {
            return false;
        }

        String numeros = cpf.replaceAll("\\D", "");   

        
        if (numeros.matches("(\\d)\\1{10}")) {
            return false;
        }

      
        int digito1 = calcularDigito(numeros, 9);
        int digito2 = calcularDigito(numeros, 10);

        return digito1 == Character.getNumericValue(numeros.charAt(9))
                && digito2 == Character.getNumericValue(numeros.charAt(10));
    }

    private static int calcularDigito(String numeros, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            int peso = quantidade + 1 - i;
            soma += Character.getNumericValue(numeros.charAt(i)) * peso;
        }
        int resultado = 11 - (soma % 11);
        return resultado >= 10 ? 0 : resultado;
    }

    public static String formatar(String cpf) {
        return cpf.replaceAll("^(\\d{3})(\\d{3})(\\d{3})(\\d{2})$", "$1.$2.$3-$4");
    }
}