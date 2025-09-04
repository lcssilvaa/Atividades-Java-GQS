package PoliPet;

public class Gato extends Animal {

    public Gato(String nome, double peso, boolean adestrado) {
        super(nome, peso, adestrado);
    }

    @Override
    public String emitirSom() {
        return "MIAU MIAU MIAU";
    }

    @Override
    public double calcularDiariaCuidado() {
        double diaria = 40 + 0.3 * getPeso();
        return diaria;
        }
    }

