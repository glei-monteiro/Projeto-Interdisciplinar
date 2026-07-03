/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modeloDao;

import modeloConection.ConexaoBD;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modeloBeans.BeansConsulta;
/**
 *
 * @author gleid
 */
public class DaoConsulta {
    ConexaoBD conex = new ConexaoBD();
    BeansConsulta mod = new BeansConsulta();
    
    public void Salvar(BeansConsulta mod){
        conex.conexao();
        try {
            PreparedStatement pst = conex.con.prepareStatement("insert into consulta (diagnostico_consulta, receita_consulta) values(?,?)");
            pst.setString(1,mod.getDiagnostico_consulta());
            pst.setString(2,mod.getReceita_consulta());
            
            pst.execute();
            JOptionPane.showMessageDialog(null, "Dados Inseridos com sucesso!");
        } catch (SQLException ex) {
           JOptionPane.showMessageDialog(null, "Erro ao inserir dados!\nErro:"+ex);
        }
        
        
    }
}
