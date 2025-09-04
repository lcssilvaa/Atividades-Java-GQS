package PoliPet;

import java.util.ArrayList;

public class Hotel {

    public static void main(String[] args) {

        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro("Bob", 25.5, true));
        animais.add(new Passaro("Piu", 0.3, false));
        animais.add(new Gato("Mimi", 4.2, false));
        animais.add(new Cachorro("Rex", 30.0, false));
        animais.add(new Passaro("Luna", 0.8, true));

        System.out.println("=== ANIMAIS NO HOTEL ===\n");
        for (int i = 0; i < animais.size(); i++) {
            Animal animal = animais.get(i);
            System.out.println((i + 1) + ". " + animal.getNome() + " - Peso: " + animal.getPeso() + "kg");
        }

        System.out.println("\n=== CUSTO DIÁRIO POR ANIMAL ===\n");
        double custoTotal = 0;
        
        for (Animal animal : animais) {
            double custo = animal.calcularDiariaCuidado();
            System.out.println(animal.getNome() + ": R$ " + String.format("%.2f", custo));
            custoTotal += custo;
        }

        System.out.println("\n=== SONS DOS ANIMAIS ===\n");
        for (Animal animal : animais) {
            System.out.print(animal.getNome() + " faz: ");
            System.out.println(animal.emitirSom());
        }

        System.out.println("\n=== RESUMO ===\n");
        System.out.println("Total de animais: " + animais.size());
        System.out.println("Custo total diário: R$ " + String.format("%.2f", custoTotal));
    }
}
