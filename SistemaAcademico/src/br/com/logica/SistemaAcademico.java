package br.com.logica;

import java.sql.Date;
import java.util.Scanner;

public class SistemaAcademico {

    public static void main(String[] args) {
        // Uso do Scanner para capturar entrada do teclado
        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno();

        try {
            System.out.println("=== SISTEMA ACADÊMICO - CADASTRO ===");

            System.out.print("Nome completo: ");
            aluno.nome = sc.nextLine().trim();

            // Loop para garantir que a data seja inserida corretamente
            while (true) {
                try {
                    System.out.print("Data de nascimento (AAAA-MM-DD): ");
                    String dataTexto = sc.nextLine().trim();
                    aluno.data_nasc = Date.valueOf(dataTexto);
                    break; // Sai do loop se a conversão der certo
                } catch (IllegalArgumentException e) {
                    System.out.println("Formato de data inválido! Use o padrão internacional: 2000-12-31");
                }
            }

            System.out.print("Sexo: ");
            aluno.sexo = sc.nextLine().trim();

            System.out.print("CPF (Ex: ###.###.###-##): ");
            aluno.cpf = sc.nextLine().trim();

            System.out.print("Endereço (Rua, Número): ");
            aluno.endereco = sc.nextLine().trim();

            System.out.print("Complemento: ");
            aluno.complemento = sc.nextLine().trim();

            System.out.print("CEP (Ex: #####-###): ");
            aluno.cep = sc.nextLine().trim();

            System.out.print("Bairro: ");
            aluno.bairro = sc.nextLine().trim();

            System.out.print("Cidade: ");
            aluno.cidade = sc.nextLine().trim();

            System.out.print("UF - Estado: (Ex:(**)");
            aluno.estado = sc.nextLine().trim();

            System.out.print("Telefone (Ex: (31)#####-####): ");
            aluno.telefone = sc.nextLine().trim();

            // Chamada do método de persistência
            System.out.println("\nProcessando informações...");
            aluno.cadastrar();

            // Exibição dos dados do objeto local
            aluno.exibirDados();

        } catch (Exception e) {
            System.out.println("\nOcorreu um erro inesperado no sistema:");
            e.printStackTrace();
        } finally {
            sc.close(); // Garante o fechamento do scanner
        }
    }
}