
package br.edu.ifpar.tsi3.tsfy.controladores;

import br.edu.ifpar.tsi3.tsfy.dominio.Usuario;
import br.edu.ifpar.tsi3.tsfy.dominio.Playlist;
import br.edu.ifpar.tsi3.tsfy.dominio.Musica;

public class PlaylistControlador {
    
    private Playlist minhasPlaylists[] = new Playlist[10];
    private int limitadorPlaylist = 0;
    
    public boolean criarPlaylist(Usuario dono, String nome, String descricao){
        if (dono == null) return false; // só usuários autenticados
        if (validarPlaylist(nome)) {
            return false;
        }
        Playlist novaPlaylist = new Playlist(dono, nome, descricao);
        this.registrarPlaylist(novaPlaylist);
        return true;
    }
    
    public boolean adicionarMusicaAPlaylist(Usuario usuario, Playlist playlist, Musica musica){
        if (usuario == null || playlist == null || musica == null) return false;
        if (playlist.getDono() == null) return false;
        if (!usuario.getCpf().equals(playlist.getDono().getCpf())) return false; // apenas dono pode modificar
        playlist.adicionarMusica(musica);
        return true;
    }

    public boolean removerMusicaAPlaylist(Usuario usuario, Playlist playlist, Musica musica){
        if (usuario == null || playlist == null || musica == null) return false;
        if (playlist.getDono() == null) return false;
        if (!usuario.getCpf().equals(playlist.getDono().getCpf())) return false; // apenas dono pode modificar
        return playlist.removerMusica(musica);
    }

    public Musica[] listarMusicasDaPlaylist(Usuario usuario, Playlist playlist){
        if (usuario == null || playlist == null) return new Musica[0];
        // permitir leitura para qualquer usuário autenticado
        return playlist.listarMusicas();
    }
   
    
    private void registrarPlaylist(Playlist novaPlaylist) {
        if (this.minhasPlaylists.length == this.limitadorPlaylist) {
            Playlist playlists[] = new Playlist[this.limitadorPlaylist + 10];
            for (int i = 0; i < this.minhasPlaylists.length; i++) {
                playlists[i] = this.minhasPlaylists[i];
            }
            this.minhasPlaylists = playlists;
        }
        this.minhasPlaylists[limitadorPlaylist++] = novaPlaylist;
    }
    
    private boolean validarPlaylist(String nome) {
        for (int i = 0; i < this.limitadorPlaylist; i++) {
            if (this.minhasPlaylists[i] != null && this.minhasPlaylists[i].getNome().equals(nome)) {
                return true;
            }
        }
        return false;
    }
    
    public Playlist[] getMinhasPlaylists() {
        return this.minhasPlaylists;
    }
}
