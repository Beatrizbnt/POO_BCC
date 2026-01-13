package apresentacao;

import dados.Usuario;
import negocio.Sistema;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;

public class JanelaPrincipal extends JFrame {

    private CardLayout cardLayout;
    private JPanel painelContainer; 
    private Sistema sistema;
    private Usuario usuarioLogado;
    private PainelPrincipal painelPrincipal;

    public JanelaPrincipal(Sistema sistema) {
        this.sistema = sistema;

        setTitle("Aplicativo de Musicas");
        setSize(900, 600); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);  
        setResizable(false);  

        cardLayout = new CardLayout();
        painelContainer = new JPanel(cardLayout);

        PainelLogin painelLogin = new PainelLogin(this, sistema);
        painelPrincipal = new PainelPrincipal(this, sistema);
     
        painelContainer.add(painelLogin, "login");
        painelContainer.add(painelPrincipal, "principal");

        add(painelContainer);

        cardLayout.show(painelContainer, "login");
    }

    public void navegarPara(String nomePainel) {
        if (nomePainel.equals("principal")) {
            painelPrincipal.carregarDados();
        }
        cardLayout.show(painelContainer, nomePainel);
    }

    public void setUsuarioLogado(Usuario usuario) {
        this.usuarioLogado = usuario;
    }

    public Usuario getUsuarioLogado() {
        return this.usuarioLogado;
    }
}