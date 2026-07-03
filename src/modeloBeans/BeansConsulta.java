/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modeloBeans;

/**
 *
 * @author gleid
 */
public class BeansConsulta {
    
    private int id_consulta;
    private int id_agenda_cod;
    private String diagnostico_consulta;
    private String receita_consulta;

    public int getId_consulta() {
        return id_consulta;
    }

    public void setId_consulta(int id_consulta) {
        this.id_consulta = id_consulta;
    }

    public int getId_agenda_cod() {
        return id_agenda_cod;
    }

    public void setId_agenda_cod(int id_agenda_cod) {
        this.id_agenda_cod = id_agenda_cod;
    }

    public String getDiagnostico_consulta() {
        return diagnostico_consulta;
    }

    public void setDiagnostico_consulta(String diagnostico_consulta) {
        this.diagnostico_consulta = diagnostico_consulta;
    }

    public String getReceita_consulta() {
        return receita_consulta;
    }

    public void setReceita_consulta(String receita_consulta) {
        this.receita_consulta = receita_consulta;
    }
    
}
