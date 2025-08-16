/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Projeto;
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
public class ProjetosController {
    
    public void salvar(Projeto projeto){
        String sql = "INSERT INTO projetos (nome, descricao, dataCriacao, dataAlteracao) VALUES (?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setString(1, projeto.getNome());
            statement.setString(2, projeto.getDescricao());
            statement.setDate(3, new Date(projeto.getDataCriacao().getTime()));
            statement.setDate(4, new Date(projeto.getDataAtualizacao().getTime()));
            statement.execute();            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar projeto" + e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null);
        }
        
    }
    
    public void atualizar(Projeto projeto){
        String sql = "UPDATE projetos SET nome = ?, descricao = ?, dataCriacao = ?, dataAlteracao = ? WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setString(1, projeto.getNome());
            statement.setString(2, projeto.getDescricao());
            statement.setDate(3, new Date(projeto.getDataCriacao().getTime()));
            statement.setDate(4, new Date(projeto.getDataAtualizacao().getTime()));
            statement.setInt(5, projeto.getId());
            statement.execute();                     
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar projeto" + e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null);
        }
    }
    
    public void apagarPorId(int idProjeto){
        String sql = "DELETE FROM projetos WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setInt(1, idProjeto);
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar projeto" + e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, null);
        }
    }
    
    public List<Projeto> buscarTodosProjetos(){
        String sql = "SELECT * FROM projetos";
        
        List<Projeto> projeto = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null; //recupera os dados do banco de dados
        
        try {
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(sql);
            
            resultSet = statement.executeQuery();
            
            while(resultSet.next()){
                Projeto projetos = new Projeto();                
                
                projetos.setId(resultSet.getInt("id"));
                projetos.setNome(resultSet.getString("nome"));
                projetos.setDescricao(resultSet.getString("descricao"));
                projetos.setDataCriacao(resultSet.getDate("dataCriacao"));
                projetos.setDataAtualizacao(resultSet.getDate("dataAlteracao"));
                
                projeto.add(projetos);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar tarefa" + e);
        } finally {
            ConnectionFactory.closeConnection(conn, statement, resultSet);
        }
        
        return projeto;
    }
    
}
