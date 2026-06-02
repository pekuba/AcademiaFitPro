package model;
public class Exercicio {
    private int id;
    private String nome;
    private String grupoMuscular;
    private int series;
    private int repeticoes;
    private double carga;
    private int idTreino;

    // Construtor com ID (usado ao listar)
    public Exercicio(int id, String nome, String grupoMuscular, int series, int repeticoes, double carga, int idTreino) {
        this.id = id;
        this.nome = nome;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
        this.idTreino = idTreino;
    }

    // Construtor sem ID (usado ao salvar)
    public Exercicio(String nome, String grupoMuscular, int series, int repeticoes, double carga, int idTreino) {
        this.nome = nome;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
        this.idTreino = idTreino;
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

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public void setGrupoMuscular(String grupoMuscular) {
        this.grupoMuscular = grupoMuscular;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public double getCarga() {
        return carga;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    public int getIdTreino() {
        return idTreino;
    }

    public void setIdTreino(int idTreino) {
        this.idTreino = idTreino;
    }
}
