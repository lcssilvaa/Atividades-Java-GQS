package GerenciamentoPlaylist;

import java.util.ArrayList;

public class Playlist {
    
    private ArrayList<Musica> musicas;
    
    public Playlist() {
        this.musicas = new ArrayList<>();
    }
    
    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Música adicionada à playlist!");
    }
    
    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("A playlist está vazia!");
        } else {
            System.out.println("Músicas na playlist:");
            for (Musica musica : musicas) {
                System.out.println(musica.getTitulo() + " - " + musica.getArtista() + " - " + musica.getDuracao());
            }
        }
    }
    
    public double calcularDuracaoTotal() {
        double duracaoTotal = 0.0;
        for (Musica musica : musicas) {
            duracaoTotal += musica.getDuracao();
        }
        return duracaoTotal;
    }
    
    public void exibirDuracaoTotal() {
        double duracaoTotal = calcularDuracaoTotal();
        System.out.println("Duração total da playlist: " + duracaoTotal + " minutos");
    }
}