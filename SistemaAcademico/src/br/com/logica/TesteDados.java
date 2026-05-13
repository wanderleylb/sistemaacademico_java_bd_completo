package br.com.logica;

// Importa a classe Connection responsável pela conexão com o banco de dados
import java.sql.Connection;

// Importa a classe PreparedStatement utilizada para executar comandos SQL
import java.sql.PreparedStatement;

// Classe principal do programa
public class TesteDados{

    // Método principal responsável por iniciar a execução do programa
    public static void main(String[] args) {

        // Bloco TRY utilizado para tratar possíveis erros
        try {

            // Cria um objeto Connection realizando a conexão com o banco
            Connection conexao = 
                Conexao.conectar();

            // Exibe mensagem caso a conexão tenha sido realizada com sucesso
            System.out.println("Conectou!");

            // Comando SQL responsável por inserir dados na tabela aluno
            // Os símbolos ? representam parâmetros que serão preenchidos depois
            String sql =
                "INSERT INTO aluno " +
                "(nome, data_nasc, sexo, cpf, endereco, complemento, cep, bairro, cidade, estado, telefone) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            // Prepara o comando SQL para execução
            // O PreparedStatement é mais seguro contra SQL Injection
            PreparedStatement stmt =
                conexao.prepareStatement(sql);

            // Define o valor do primeiro parâmetro: nome
            stmt.setString(1, "Wagner");

            // Define a data de nascimento no formato AAAA-MM-DD
            stmt.setString(2, "1968-02-24");

            // Define o sexo
            stmt.setString(3, "Masculino");

            // Define o CPF
            stmt.setString(4, "690.276.649-45");

            // Define o endereço
            stmt.setString(5, "Rua São Tiago, 183");

            // Define o complemento do endereço
            stmt.setString(6, "Casa B");

            // Define o CEP
            stmt.setString(7, "30260.500");

            // Define o bairro
            stmt.setString(8, "Santa Efigênia");

            // Define a cidade
            stmt.setString(9, "Belo Horizonte");

            // Define o estado
            stmt.setString(10, "MG");

            // Define o telefone
            stmt.setString(11, "(31)98719-6356");

            // Executa o comando INSERT no banco de dados
            // O retorno informa quantas linhas foram inseridas
            int resultado =
                stmt.executeUpdate();

            // Exibe a quantidade de registros inseridos
            System.out.println(
                "Linhas inseridas: " + resultado
            );

            // Fecha o objeto PreparedStatement
            stmt.close();

            // Fecha a conexão com o banco de dados
            conexao.close();

        } catch (Exception e) {

            // Exibe mensagem de erro caso aconteça alguma exceção
            System.out.println(
                "ERRO:"
            );

            // Mostra detalhes completos do erro
            e.printStackTrace();
        }
    }
}