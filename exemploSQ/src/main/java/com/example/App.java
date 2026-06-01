package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class App {

    // Security Hotspot: credencial hardcoded
    private static final String SENHA_BANCO = "admin123";

    public static void main(String[] args) {
        System.out.println("Iniciando aplicação..."); // Code Smell

        App app = new App();
        app.processarDados();
        app.processarDadosDuplicado(); // Duplicação proposital

        app.buscarUsuario("1 OR 1=1"); // Vulnerability/Hotspot: SQL montado por concatenação
        app.gerarTokenInseguro(); // Security Hotspot: Random para token
    }

    public void processarDados() {
        List<String> dados = new ArrayList<>();
        dados.add("Dado1");
        dados.add("Dado2");
        dados.add("Dado3");

        String x = "Não usado"; // Code Smell: variável não utilizada

        for (String dado : dados) {
            if (dado.equals("Dado1")) {
                System.out.println("Processando " + dado);
            } else if (dado.equals("Dado2")) {
                System.out.println("Processando " + dado);
            } else if (dado.equals("Dado3")) {
                System.out.println("Processando " + dado);
            } else {
                System.out.println("Desconhecido");
            }
        }

        try {
            int resultado = 10 / 0; // Bug: divisão por zero
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            // Code Smell: catch vazio
        }
    }

    public void processarDadosDuplicado() {
        List<String> dados = new ArrayList<>();
        dados.add("Dado1");
        dados.add("Dado2");
        dados.add("Dado3");

        for (String dado : dados) {
            if (dado.equals("Dado1")) {
                System.out.println("Processando " + dado);
            } else if (dado.equals("Dado2")) {
                System.out.println("Processando " + dado);
            } else if (dado.equals("Dado3")) {
                System.out.println("Processando " + dado);
            } else {
                System.out.println("Desconhecido");
            }
        }
    }

    public void buscarUsuario(String idUsuario) {
        try {
            Connection conexao = DriverManager.getConnection(
                    "jdbc:h2:mem:test",
                    "admin",
                    SENHA_BANCO
            );

            Statement stmt = conexao.createStatement();

            // Vulnerability/Security Hotspot: SQL Injection
            String sql = "SELECT * FROM usuario WHERE id = " + idUsuario;

            stmt.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace(); // Code Smell
        }
    }

    public String gerarTokenInseguro() {
        Random random = new Random(); // Security Hotspot
        return "TOKEN-" + random.nextInt(999999);
    }
}