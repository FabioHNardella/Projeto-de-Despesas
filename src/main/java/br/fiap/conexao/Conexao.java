package br.fiap.conexao;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static String URL = "jdbc:oracle:thin:@ORACLE.FIAP.COM.BR:1521:ORCL";
    private static String USER = "rm555537";
    private static String PASSWORD = "051205";

    private Conexao(){}

    public static Connection conectar() {
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch(SQLException e){
            System.out.println("Erro ao conectar no banco\n" + e);
        }
        return null;
    }
}
