package com.sgp.modelos;

public class Serie {

    // Atributos
    private String nome;
    private int temporadas;
    private boolean finalizada;

    // Construtor vazio (valores padrão)
    public Serie() {
        this.nome = "Não informado";
        this.temporadas = 0;
        this.finalizada = false;
    }

    // Construtor com parâmetros
    public Serie(String nome, int temporadas) {
        this.nome = nome;
        this.temporadas = temporadas;
        this.finalizada = false;
    }

    // Método público (igual ao saudacao da Pessoa)
    public void informacao() {
        System.out.println("Série: " + nome);
        if (finalizada) {
            System.out.println("Status: Finalizada");
        } else {
            System.out.println("Status: Em andamento");
        }
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public void setFinalizada(boolean finalizada) {
        this.finalizada = finalizada;
    }

    // toString
    @Override
    public String toString() {
        return "Serie{" +
                "nome='" + nome + '\'' +
                ", temporadas=" + temporadas +
                ", finalizada=" + finalizada +
                '}';
    }
}