package com.financeiro.controlefinanceiro.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:financeiro.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void inicializarBanco() {
        String sqlCategorias = """
                CREATE TABLE IF NOT EXISTS categorias (
                    id   INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL UNIQUE
                )""";

        String sqlTransacoes = """
                CREATE TABLE IF NOT EXISTS transacoes (
                    id           INTEGER PRIMARY KEY AUTOINCREMENT,
                    descricao    TEXT    NOT NULL,
                    valor        REAL    NOT NULL,
                    data         TEXT    NOT NULL,
                    tipo         TEXT    NOT NULL,
                    categoria_id INTEGER,
                    FOREIGN KEY (categoria_id) REFERENCES categorias(id)
                )""";

        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlCategorias);
            stmt.execute(sqlTransacoes);
        } catch (SQLException e) {
            System.err.println("Erro ao inicializar banco: " + e.getMessage());
        }
    }
}
