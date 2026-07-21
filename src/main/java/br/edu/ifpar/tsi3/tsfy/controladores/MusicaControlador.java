package br.edu.ifpar.tsi3.tsfy.controladores;

import br.edu.ifpar.tsi3.tsfy.dominio.Musica;
import java.util.ArrayList;

public class MusicaControlador {

    private ArrayList<Musica> todasAsMusicas = new ArrayList<>();
    
    // Validação de existência: Como sei que a música ja não existe?
    public boolean registrarMusica(String titulo, String compositor, String interprete, Double duracao) {
        for (Musica m : todasAsMusicas) {
            if (m.getTitulo().equalsIgnoreCase(titulo) && m.getInterprete().equalsIgnoreCase(interprete)) {
                return false; // Música já cadastrada
            }
        }
        return true;

    }
    
    public ArrayList<Musica> listarTodas() {
        return this.todasAsMusicas;
    }
    
    public Musica buscarPorId(int id) {
        if (id >= 0 && id < this.todasAsMusicas.size()){
            return this.todasAsMusicas.get(id);
        }
        return null;
    }
    
    public boolean editarMusica(int id, String titulo, String compositor, String interprete, Double duracao) {
        Musica musica = buscarPorId(id);
        if (musica != null) {
            musica.setTitulo(titulo);
            musica.setCompositor(compositor);
            musica.setInterprete(interprete);
            musica.setDuracao(duracao);
            return true;
        }
        return false;
    }
    
    public boolean removerMusica(int id){
        if (id >= 0 && id < this.todasAsMusicas.size()){
            this.todasAsMusicas.remove(id);
            return true;
        }
        return false;
    }
}
