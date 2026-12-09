package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static String env(String nome, String padrao) {

        String valor = System.getenv(nome);
        if (valor == null || valor.isBlank()) {
            return padrao;
        } else {
            return valor;
        }
    }

    public static Connection getConnection() {

        String host = env("DB_HOST", "localhost");
        String port = env("DB_PORT", "5432");
        String database = env("DB_NAME", "loja");
        String user = env("DB_USER", "postgres");
        String password = env("DB_PASSWORD", "root");

        String url = "jdbc:postgresql://" + host + ":" + port + "/" + database;

        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, password);

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Erro ao se conectar ao banco", e);
        }
    }
}
