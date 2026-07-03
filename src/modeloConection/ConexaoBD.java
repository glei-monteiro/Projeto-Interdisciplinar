/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modeloConection;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author gleid
 */
public class ConexaoBD {

    public static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    public Statement stm;
    public ResultSet rs;
    public static Connection con;
    
    
    private String driver = "org.postgresql.Driver";
    private String caminho = "jdbc:postgresql://localhost:5432/projetoclinica";
    private String usuario = "postgres" ;
    private String senha = "0109" ;
    
    
    public Connection conexao(){
       try{
         
		System.setProperty("jdbc.Drivers", driver);
		con=DriverManager.getConnection(caminho, usuario, senha);
               // JOptionPane.showMessageDialog (null, "Conexão eefetuada com sucesso!");
}
catch (SQLException ex) {
	    JOptionPane.showMessageDialog (null, "Erro de conexão!\n"+ex.getMessage());
}
       return con;
    }
    public void executaSql(String sql){
        try {
            stm = con.createStatement(rs.TYPE_SCROLL_INSENSITIVE,rs.CONCUR_READ_ONLY);
            rs = stm.executeQuery(sql);
            
        } catch (SQLException ex) {
         JOptionPane.showMessageDialog (null, "Erro ExecutaSql!\n"+ex.getMessage());
        }
        
    }
    public void desconecta() {

           try{
		con.close();
               // JOptionPane.showMessageDialog (null, "Desconectado!");
}
catch (SQLException ex) {
        JOptionPane.showMessageDialog (null, "Erro ao desconectar!\n"+ex.getMessage());
            
            
        }
        }
    
    
}
