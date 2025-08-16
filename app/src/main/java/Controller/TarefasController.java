/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Tarefa;
import Util.ConnectionFactory;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gaby8
 */
public class TarefasController {
    
    public void salvar(Tarefa tarefa ){
        String sql = "INSERT INTO tarefas ( idProjetos, nome, descricao, notas, dataEntrega, dataCriacao, dataAtualizacao, completo ) VALUES ( ?,?,?,?,?,?,?,?)";        
        
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setInt(1, tarefa.getIdProjetos());
            statement.setString(2, tarefa.getNome());
            statement.setString(3, tarefa.getDescricao());
            statement.setString(4, tarefa.getNotas());
            statement.setDate(5, new Date(tarefa.getDataFinalizacao().getTime()));
            statement.setDate(6, new Date(tarefa.getDataCriacao().getTime()));
            statement.setDate(7, new Date(tarefa.getDataAtualizacao().getTime()));
            statement.setBoolean(8, tarefa.isCompleto());
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar tarefa" + e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null);
        }
    }
    
    public void atualizar(Tarefa tarefa){
        String sql = "UPDATE tarefas SET idProjetos = ?, nome = ?, descricao = ?, notas = ?, dataEntrega = ?, dataCriacao = ?, dataAtualizacao = ?, completo = ? WHERE id = ?" ;
        
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql); 
            
            statement.setInt(1, tarefa.getIdProjetos());
            statement.setString(2, tarefa.getNome());
            statement.setString(3, tarefa.getDescricao());
            statement.setString(4, tarefa.getNotas());
            statement.setDate(5, new Date(tarefa.getDataFinalizacao().getTime()));
            statement.setDate(6, new Date(tarefa.getDataCriacao().getTime()));
            statement.setDate(7, new Date(tarefa.getDataAtualizacao().getTime()));
            statement.setBoolean(8, tarefa.isCompleto());
            statement.setInt(9, tarefa.getId());
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar tarefa" + e.getMessage(), e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null);
        }
    }
    
    public void apagarPorId(int idTarefa){
        String sql = "DELETE FROM tarefas WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement statement = null; 
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql); //prepara o comando sql que vai ser executado no banco, evitar injeção SQL INJECTION
            statement.setInt(1, idTarefa);
            statement.execute();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar tarefa" + e.getMessage(), e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null); //fecha a conexão com o banco de dados
        }
    }
    
    public List<Tarefa> buscarTodosTarefas(int idTarefa){
        String sql = "SELECT * FROM tarefas WHERE idProjetos = ?";

        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        
        List<Tarefa> tarefa = new ArrayList<>() ;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setInt(1 , idTarefa);
            resultSet = statement.executeQuery();
            
            while(resultSet.next()){
                Tarefa tarefas = new Tarefa();
                
                tarefas.setId(resultSet.getInt("id"));
                tarefas.setIdProjetos(resultSet.getInt("idProjetos"));
                tarefas.setNome(resultSet.getString("nome"));
                tarefas.setDescricao(resultSet.getString("descricao"));
                tarefas.setNotas(resultSet.getString("notas"));
                tarefas.setNome(resultSet.getString("nome"));
                tarefas.setDataFinalizacao(resultSet.getDate("dataEntrega"));
                tarefas.setDataCriacao(resultSet.getDate("dataCriacao"));
                tarefas.setDataAtualizacao(resultSet.getDate("dataAtualizacao"));
                tarefas.setCompleto(resultSet.getBoolean("completo"));
                
                tarefa.add(tarefas);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar tarefa " + e.getMessage(), e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, resultSet);
        }
        
        return tarefa;
    }
    
}
