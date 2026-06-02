package model;
import java.time.LocalDate;

public class Treino {
    private int id;
    private String nome;
    private String tipo;
    private String observacoes;
    private LocalDate dataInicio;
    private int idUsuario;

    // Construtor com ID (usado para listar)
    public Treino(int id, String nome, String tipo, String observacoes, LocalDate dataInicio, int idUsuario) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.observacoes = observacoes;
        this.dataInicio = dataInicio;
        this.idUsuario = idUsuario;
    }

    // Construtor sem ID (usado para salvar)
    public Treino(String nome, String tipo, String observacoes, LocalDate dataInicio, int idUsuario) {
        this.nome = nome;
        this.tipo = tipo;
        this.observacoes = observacoes;
        this.dataInicio = dataInicio;
        this.idUsuario = idUsuario;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    @Override
    public String toString() {
        return nome;
    }


}
