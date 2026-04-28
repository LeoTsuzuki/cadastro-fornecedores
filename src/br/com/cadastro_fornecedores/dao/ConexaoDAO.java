package br.com.cadastro_fornecedores.dao;
import java.sql.*;

public class ConexaoDAO {
   public static Connection con = null;
   
 public ConexaoDAO(){
     
 }
 
 public static void CloseDB() {
     try{
         con.close();
     }
     catch(Exception e){
         
     }
 }
 

    public static void ConnectDB(){
        try{
            String dsn = "cadastro_fornecedores";
            String user = "postgres";
            String senha = "postdba";
            
            DriverManager.registerDriver(new org.postgresql.Driver());
            
            String url = "jdbc:postgresql://localhost:5432/" + dsn;
            
            con = DriverManager.getConnection(url, user, senha);
            con.setAutoCommit(false);
            
            if(con == null){
                System.out.println("erro ao abrir o banco");
            } // fecha o if
        } // fecha o try
        
        catch(Exception e){
            System.out.println("Problema ao abrir a base de dados:" +
                    e.getMessage());
        } // fecha o catch
        
    } // feacha o connectdb

}