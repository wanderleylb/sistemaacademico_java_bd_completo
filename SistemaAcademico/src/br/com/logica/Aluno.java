package br.com.logica;

// Importações necessárias para conexão com o banco
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

// Classe que representa um aluno
public class Aluno {

    // =========================
    // ATRIBUTOS DA CLASSE
    // =========================

    // Código identificador do aluno
    int codigo;

    // Nome do aluno
    String nome;

    // Data de nascimento
    Date data_nasc;

    // Sexo do aluno
    String sexo;

    // CPF do aluno
    String cpf;

    // Endereço completo
    String endereco;

    // Complemento do endereço
    String complemento;

    // CEP
    String cep;

    // Bairro
    String bairro;

    // Cidade
    String cidade;

    // Estado
    String estado;

    // Telefone
    String telefone;

    // =========================
    // MÉTODO PARA EXIBIR DADOS
    // =========================

    // Método responsável por mostrar os dados do aluno no console
    public void exibirDados() {

        System.out.println("\n=== DADOS DO ALUNO ===");

        System.out.println("Nome: " + nome);
        System.out.println("Data nascimento: " + data_nasc);
        System.out.println("Sexo: " + sexo);
        System.out.println("CPF: " + cpf);
        System.out.println("Endereço: " + endereco);
        System.out.println("Complemento: " + complemento);
        System.out.println("CEP: " + cep);
        System.out.println("Bairro: " + bairro);
        System.out.println("Cidade: " + cidade);
        System.out.println("Estado: " + estado);
        System.out.println("Telefone: " + telefone);
    }

    // ======================================
    // MÉTODO RESPONSÁVEL POR CADASTRAR DADOS
    // ======================================

    public void cadastrar() {

        // Comando SQL responsável por inserir os dados na tabela aluno
        // Os símbolos ? representam parâmetros que serão preenchidos depois
        String sql = "INSERT INTO aluno "
                + "(nome, data_nasc, sexo, cpf, endereco, complemento, cep, bairro, cidade, estado, telefone) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        // TRY-WITH-RESOURCES
        // Esse tipo de try fecha automaticamente a conexão ao final
        try (Connection conexao = Conexao.conectar()) {

            // Verifica se a conexão falhou
            if (conexao == null) {

                System.out.println("Erro: Não foi possível estabelecer conexão com o banco.");

                // Encerra o método caso a conexão falhe
                return;
            }

            // Prepara o comando SQL para execução
            // O PreparedStatement é mais seguro contra SQL Injection
            PreparedStatement stmt = conexao.prepareStatement(sql);

            // ===================================================
            // ASSOCIA OS DADOS DOS ATRIBUTOS AOS ? DO SQL
            // ===================================================

            // Define o valor do primeiro ?
            stmt.setString(1, nome);

            // Define o valor do segundo ?
            stmt.setDate(2, data_nasc);

            // Define o valor do terceiro ?
            stmt.setString(3, sexo);

            // Define o valor do quarto ?
            stmt.setString(4, cpf);

            // Define o valor do quinto ?
            stmt.setString(5, endereco);

            // Define o valor do sexto ?
            stmt.setString(6, complemento);

            // Define o valor do sétimo ?
            stmt.setString(7, cep);

            // Define o valor do oitavo ?
            stmt.setString(8, bairro);

            // Define o valor do nono ?
            stmt.setString(9, cidade);

            // Define o valor do décimo ?
            stmt.setString(10, estado);

            // Define o valor do décimo primeiro ?
            stmt.setString(11, telefone);

            // ====================================
            // EXECUTA O COMANDO INSERT NO MYSQL
            // ====================================

            // executeUpdate() retorna a quantidade de linhas afetadas
            int linhas = stmt.executeUpdate();

            // Verifica se o INSERT funcionou
            if (linhas > 0) {

                System.out.println("\n[SUCESSO] Aluno gravado no banco de dados!");

            } else {

                System.out.println("\n[AVISO] Nenhuma linha foi inserida.");
            }

            // Fecha o PreparedStatement manualmente
            stmt.close();

        } catch (Exception e) {

            // Captura possíveis erros durante o cadastro
            System.out.println("\nERRO AO GRAVAR NO BANCO:");

            // Mostra a mensagem do erro
            System.out.println("Mensagem: " + e.getMessage());
        }
    }
}