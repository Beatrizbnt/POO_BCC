package apresentacao;

import java.awt.EventQueue;
import javax.swing.UIManager;
import dados.Artista;
import dados.Musica;
import dados.Usuario;
import negocio.Sistema;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Musica> musicas = new ArrayList<>();
        Sistema appMusica = new Sistema();

        try {
            Usuario u1 = appMusica.cadastrarUsuario("Caio", "caio@email.com", "senha1");
            Usuario u2 = appMusica.cadastrarUsuario("Monica", "monica@email.com", "senha2");

            Artista a1 = appMusica.cadastrarArtista("Queen");
            Artista a2 = appMusica.cadastrarArtista("Roberto Carlos");
            
            
            Musica m1 = new Musica("Don't Stop Me Now", "musicas/Dont_Stop_Me_Now.mp3", 180);
            m1.addArtista(a1);
            a1.addMusica(m1); 
            musicas.add(m1); 

            Musica m2 = new Musica("Força Estranha", "musicas/Forca_Estranha.mp3", 180);
            m2.addArtista(a2);
            a2.addMusica(m2); 
            musicas.add(m2); 

            appMusica.criarPlaylist("Músicas Favoritas", u1);
            appMusica.adicionarMusicaPlaylist(u1, "Músicas Favoritas", m1);

            appMusica.criarPlaylist("Músicas MPB", u2);
            appMusica.adicionarMusicaPlaylist(u2, "Músicas MPB", m2);

        } catch (Exception e) {
            System.err.println("Erro ao carregar dados iniciais. Verifique o código e o caminho do MP3.");
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.err.println("Não foi possível definir o LookAndFeel nativo.");
                }
                
                JanelaPrincipal janela = new JanelaPrincipal(appMusica);
                janela.setVisible(true);
            }
        });
    }
}