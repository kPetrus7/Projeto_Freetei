package data;

import java.sql.Connection;

public class Conexao {
    private Connection connection;
    public Connection getConnection() {
        return connection;
    }
    public Conexao(){
        String url = "jdbc:sqlserver://LAB01-Prof:1433;databaseName=bdFreetei;encrypt=false;trustServerCertificate=true";
        String usuario = "dbUser_milton";   
        String senha = "#3164Mlt#";
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = java.sql.DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexão estabelecida.");
        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}
