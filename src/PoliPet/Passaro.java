package PoliPet;

public class Passaro extends Animal {

    public Passaro(String nome, double peso, boolean raro) {
        super(nome, peso, raro);
        this.raro = raro;
    }

    boolean raro;

    @Override
    public String emitirSom() {
        return "PIU PIUU PIU PIU";
    }

    @Override
    public double calcularDiariaCuidado() {
        if (raro) {
            double diariaSeRaro = 30 + (0.1 * getPeso()) + 5;
            return diariaSeRaro;
        }
        else {
            double diaria = 30 + (0.1 * getPeso());
            return diaria;
        }
    }
}
