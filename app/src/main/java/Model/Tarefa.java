/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author gaby8
 */
public class Tarefa {
    
    private int id;
    private int idProjetos;
    private String nome;
    private String descricao;
    private String notas;
    private boolean completo;
    private Date dataFinalizacao;
    private Date dataCriacao;
    private Date dataAtualizacao;

    public Tarefa(int id, int idProjetos, String nome, String descricao, String notas, boolean completo, Date dataFinalizacao, Date dataCriacao, Date dataAtualizacao) {
        this.id = id;
        this.idProjetos = idProjetos;
        this.nome = nome;
        this.descricao = descricao;
        this.notas = notas;
        this.completo = completo;
        this.dataFinalizacao = dataFinalizacao;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }
    
     public Tarefa(){
         this.dataCriacao = new Date();
     }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdProjetos() {
        return idProjetos;
    }

    public void setIdProjetos(int idProjetos) {
        this.idProjetos = idProjetos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public boolean isCompleto() {
        return completo;
    }

    public void setCompleto(boolean completo) {
        this.completo = completo;
    }

    public Date getDataFinalizacao() {
        return dataFinalizacao;
    }

    public void setDataFinalizacao(Date dataFinalizacao) {
        this.dataFinalizacao = dataFinalizacao;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(Date dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
    
    

    @Override
    public String toString() {
        return "Tarefa{" + "id=" + id + ", idProjeto=" + idProjetos + ", nome=" + nome + ", descricao=" + descricao + ", notas=" + notas + ", completo=" + completo + ", dataFinalizacao=" + dataFinalizacao + ", dataCriacao=" + dataCriacao + ", dataAtualizacao=" + dataAtualizacao + '}';
    }
    
}
