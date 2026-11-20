package com.edu.agenda.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Compromisso {
    private int codigo;
    private String descricao;
    private LocalDate dataCompromisso;
    private LocalTime horario;
    private String nomeContato;
    private String telefone;
    private String situacao; // "PENDENTE" ou "CONCLUIDO"

    public Compromisso(){
        this.situacao = "PENDENTE";
    }

    public Compromisso(String descricao, LocalDate dataCompromisso, LocalTime horario, String nomeContato, String telefone, String situacao) {
        this.descricao = descricao;
        this.dataCompromisso = dataCompromisso;
        this.horario = horario;
        this.nomeContato = nomeContato;
        this.telefone = telefone;
        this.situacao = situacao;
    }

    public Compromisso(int codigo, String descricao, LocalDate dataCompromisso, LocalTime horario, String nomeContato, String telefone, String situacao){
        this(descricao, dataCompromisso, horario, nomeContato, telefone, situacao);
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataCompromisso() {
        return dataCompromisso;
    }

    public void setDataCompromisso(LocalDate dataCompromisso) {
        this.dataCompromisso = dataCompromisso;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getNomeContato() {
        return nomeContato;
    }

    public void setNomeContato(String nomeContato) {
        this.nomeContato = nomeContato;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString(){
        return "Compromisso{" +
                "codigo=" + codigo +
                ", descricao='" + descricao + '\'' +
                ", data=" + dataCompromisso +
                ", horario=" + horario +
                ", contato='" + nomeContato + '\'' +
                ", situacao='" + situacao + '\'' +
                '}';
    }
}
