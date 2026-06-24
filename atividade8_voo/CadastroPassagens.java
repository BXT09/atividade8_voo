package JDBC_1Pratica.atividade8_voo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class CadastroPassagens {

    // Banco de dados focado em linhas aéreas
    private static final String URL = "jdbc:mysql://localhost:3306/aeroporto_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Coloque a senha do seu MySQL

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. Lendo os dados da Passagem
        System.out.println("=== SISTEMA DE PASSAGENS AÉREAS ===");

        System.out.print("Digite o nome completo do passageiro: ");
        String passageiro = teclado.nextLine();

        System.out.print("Digite o código do voo (ex: G3-1422): ");
        String numeroVoo = teclado.nextLine();

        System.out.print("Digite a cidade de Origem: ");
        String origem = teclado.nextLine();

        System.out.print("Digite a cidade de Destino: ");
        String destino = teclado.nextLine();

        // Linha (conn) e mensageiro (stmt) declarados fora do try
        Connection conn = null;
        Statement stmt = null;

        try {
            // 2. Conectando ao banco
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // 3. Criando o mensageiro
            stmt = conn.createStatement();

            // 4. Montando a String SQL com concatenação (+)
            // Repare bem: como TODAS as quatro variáveis são textos (Strings),
            // todas elas precisam das aspas simples '...' na montagem!
            String sql = "INSERT INTO Passagens (passageiro, numero_voo, origem, destino) VALUES ("
                    + "'" + passageiro + "', "
                    + "'" + numeroVoo + "', "
                    + "'" + origem + "', "
                    + "'" + destino + "')";

            // 5. Executando o comando
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("\n Sucesso: Passagem de " + passageiro + " para o voo " + numeroVoo + " emitida!");
            }

        } catch (SQLException e) {
            System.err.println("\n Erro no banco de dados: " + e.getMessage());
        } finally {
            // 6. Fechando tudo manualmente no final
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexões: " + e.getMessage());
            }
            teclado.close();
        }
    }
}