package br.com.logica;

// Importa a classe Connection utilizada para representar
// uma conexão ativa com o banco de dados
import java.sql.Connection;

// Importa a classe DriverManager responsável por gerenciar
// as conexões JDBC com o banco de dados
import java.sql.DriverManager;

// Classe responsável pela conexão com o banco de dados
public class Conexao {

    // Método público e estático que retorna uma conexão
    // Esse método poderá ser chamado de qualquer outra classe
    // sem precisar criar um objeto da classe Conexao
    public static Connection conectar() {

        // Bloco TRY utilizado para tentar realizar a conexão
        try {

            // URL de conexão JDBC
            // jdbc:mysql:// -> indica que será utilizado o banco MySQL
            // localhost -> servidor local da máquina
            // 3306 -> porta padrão do MySQL
            // sis_academico -> nome do banco de dados
            String url =
                "jdbc:mysql://localhost:3306/sis_academico";

            // Usuário do banco de dados MySQL
            String usuario = "root";

            // Senha do banco de dados
            // Neste exemplo a senha está vazia
            String senha = "";

            // DriverManager.getConnection()
            // realiza a conexão utilizando:
            // URL + usuário + senha
            //
            // Caso a conexão seja bem-sucedida,
            // será retornado um objeto Connection
            return DriverManager.getConnection(
                    url,
                    usuario,
                    senha
            );

        } catch (Exception e) {

            // Caso aconteça algum erro na conexão,
            // será exibida uma mensagem no console
            System.out.println("Erro na conexão:");

            // Exibe a mensagem detalhada do erro
            System.out.println(e.getMessage());

            // Retorna null indicando que a conexão falhou
            return null;
        }
    }
}
                                                                        