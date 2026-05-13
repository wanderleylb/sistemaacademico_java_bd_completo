package br.com.logica;

// Importa a classe Connection,
// responsável por representar
// uma conexão ativa com o banco de dados
import java.sql.Connection;

// Classe utilizada para testar
// a conexão com o banco MySQL
public class TesteConexao1 {

    // Método principal do programa
    public static void main(String[] args) {

        // Chama o método conectar()
        // da classe Conexao
        //
        // O método retornará:
        // • um objeto Connection se conectar corretamente
        // • null caso aconteça algum erro
        Connection conn = Conexao.conectar();

        // Verifica se a conexão foi criada
        if(conn != null) {

            // Mensagem exibida caso a conexão
            // tenha sido realizada com sucesso
            System.out.println(
                "Conectado com sucesso!"
            );

        } else {

            // Mensagem exibida caso ocorra
            // falha na conexão
            System.out.println(
                "Erro na conexão!"
            );
        }
    }
}                                                    