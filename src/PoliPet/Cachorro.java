package PoliPet;

public class Cachorro extends Animal {

    public Cachorro(String nome, double peso, boolean adestrado) {
        super(nome, peso, adestrado);
    }

    boolean adestrado;
    String tipo = "Cachorro";

    @Override
    public String emitirSom() {
        return "AU AU AU AU";
    }

    @Override
    public double calcularDiariaCuidado() {
        if (adestrado) {
            double diariaSeAdestrado = 50 + 10 + (0.5 * getPeso());
            return diariaSeAdestrado;
        }
                else {
                    double diaria = 50 + (0.5 * getPeso());
                return diaria;
            }
        }
    }
