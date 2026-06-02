package model;
import java.time.LocalDate;

public class AvaliacaoFisica {
    private int id;
    private int idUsuario;
    private double peso;
    private double altura;
    private double percentualGordura;
    private LocalDate dataAvaliacao;

    public AvaliacaoFisica(int id, int idUsuario, double peso, double altura, double percentualGordura, LocalDate dataAvaliacao) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.peso = peso;
        this.altura = altura;
        this.percentualGordura = percentualGordura;
        this.dataAvaliacao = dataAvaliacao;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double getPercentualGordura() {
        return percentualGordura;
    }

    public LocalDate getDataAvaliacao() {
        return dataAvaliacao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setPercentualGordura(double percentualGordura) {
        this.percentualGordura = percentualGordura;
    }

    public void setDataAvaliacao(LocalDate dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }
}
