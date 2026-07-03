/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modeloBeans;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author gleid
 */
public class BeansHora {
   public String hora;
    SimpleDateFormat horaFormatada = new SimpleDateFormat("HH:mm:ss");
    
    public void ler_hora(){
    
        Date horaAtual = new Date();
        hora = horaFormatada.format(horaAtual);
        
        
    }
    
    
    
}
