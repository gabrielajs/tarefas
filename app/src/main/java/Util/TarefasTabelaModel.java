/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import Model.Tarefa;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author gaby8
 */
public class TarefasTabelaModel extends AbstractTableModel{
    
    String[] columns = {"Nome", "Descrição", "Prazo", "Tarefa Concluida", "Editar", "Excluir"};
    List<Tarefa> tarefa = new ArrayList();
    

    @Override
    public int getRowCount() {
        return tarefa.size(); //quantidade de linhas
    }

    @Override
    public int getColumnCount() {
        return columns.length; //quantidade colunas
    }
    
    //para a tabela ter titulo
    @Override
    public String getColumnName(int columnIndex){
        return columns[columnIndex];
    }
    
    //coluna tarefa concluida se tornar editavel
    public boolean isCellEditable(int rowIndex, int columnIndex){
        if(columnIndex == 3)
            return true;
        else
            return false;
        
        //return columnIndex == 3 poderia utilizar apenas dessa maneira
        
    }
    
    //carregando tabela com columnas especifica string, boolean, data
    @Override
    public Class<?> getColumnClass(int columnIndex){
        if(tarefa.isEmpty()){
            return Object.class;
        }
        
        return this.getValueAt(0, columnIndex).getClass();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return tarefa.get(rowIndex).getNome();
            case 1:
                return tarefa.get(rowIndex).getDescricao();
            case 2: 
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                return dateFormat.format(tarefa.get(rowIndex).getDataFinalizacao());
            case 3:
                return tarefa.get(rowIndex).isCompleto();
            case 4:
                return "";
            case 5:
                return "";
            default:
                return "Dados não encontrados"; 
        }
    }
    
    //definindo o valor do campo completo se vai estar marcado ou não
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex){
       tarefa.get(rowIndex).setCompleto((boolean) aValue) ;
    }

    public String[] getColumns() {
        return columns;
    }

    public List<Tarefa> getTarefa() {
        return tarefa;
    }

    public void setTarefa(List<Tarefa> tarefa) {
        this.tarefa = tarefa;
    }
    
    
    
    
}
