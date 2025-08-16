/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import Model.Tarefa;
import java.awt.Color;
import java.awt.Component;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author gaby8
 */
public class DeadlineColorCell extends DefaultTableCellRenderer {
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        label.setHorizontalAlignment(CENTER); //centralizar label
        
        TarefasTabelaModel tarefasTabelaModel = (TarefasTabelaModel) table.getModel();
        
        Tarefa tarefa = tarefasTabelaModel.getTarefa().get(row);
        
        //verifica se a data da finalização está depois de hoje
        if(tarefa.getDataFinalizacao().after(new Date())){
            label.setBackground(Color.green);
        } else{
            label.setBackground(Color.red);
        }
        
        return label;
    }
    
    
    
}
