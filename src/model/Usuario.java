package model;
public class Usuario {
    private int id;
    private String nome;
    private String senha;
    private double peso;
    private double altura;
    private int diasTreino;
    private String meta;

    public Usuario(String nome, String senha, double peso, double altura, int diasTreino, String meta) {
        this.nome = nome;
        this.senha = senha;
        this.peso = peso;
        this.altura = altura;
        this.diasTreino = diasTreino;
        this.meta = meta;
    }

    public Usuario(int id, String nome, String senha, double peso, double altura, int diasTreino, String meta) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.peso = peso;
        this.altura = altura;
        this.diasTreino = diasTreino;
        this.meta = meta;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getDiasTreino() {
        return diasTreino;
    }

    public void setDiasTreino(int diasTreino) {
        this.diasTreino = diasTreino;
    }

    public String getMeta() {
        return meta;
    }

    public void setMeta(String meta) {
        this.meta = meta;
    }
}
