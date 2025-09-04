package PoliPet;

public abstract class Animal {

    private String nome;
    private double peso;

    public Animal(String nome, double peso, boolean adestrado) {
       this.nome = nome;
       this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

    public String getNome() {
        return nome;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String emitirSom();

    public abstract double calcularDiariaCuidado();
}




