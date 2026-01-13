package apresentacao;

import javax.swing.*;
import java.awt.*;
import dados.Usuario;
import negocio.Sistema;

public class PainelLogin extends JPanel {
    private JanelaPrincipal janela;
    private Sistema sistema;
    
    private JTextField campoEmail;
    private JPasswordField campoSenha;
    private JButton botaoLogin;
    private JButton botaoCadastrar;
    private JLabel labelMensagem;

    public PainelLogin(JanelaPrincipal janela, Sistema sistema) {
        this.janela = janela;
        this.sistema = sistema;
 
        setLayout(new GridBagLayout());
        
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); 
        gbc.fill = GridBagConstraints.HORIZONTAL; 

        JLabel titulo = new JLabel("Spotify - APP de Músicas");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; 
        add(titulo, gbc);

        gbc.gridy++; 
        gbc.gridwidth = 1; 
        gbc.anchor = GridBagConstraints.EAST; 
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST; 
        gbc.fill = GridBagConstraints.HORIZONTAL;
        campoEmail = new JTextField(20);
        add(campoEmail, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Senha:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        campoSenha = new JPasswordField(20);
        add(campoSenha, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        labelMensagem = new JLabel(" ", SwingConstants.CENTER);
        labelMensagem.setForeground(Color.RED);
        add(labelMensagem, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botaoLogin = new JButton("Entrar");
        botaoCadastrar = new JButton("Cadastrar");
        painelBotoes.add(botaoLogin);
        painelBotoes.add(botaoCadastrar);

        gbc.gridy++;
        add(painelBotoes, gbc);

        // --- Ações (Listeners) ---
        
        botaoLogin.addActionListener(e -> realizarLogin());
        
        botaoCadastrar.addActionListener(e -> abrirCadastro());
        
        // Permite login com Enter no campo de senha
        campoSenha.addActionListener(e -> realizarLogin());
    }

    private void realizarLogin() {
        String email = campoEmail.getText().trim();
        String senha = new String(campoSenha.getPassword());

        if (email.isEmpty() || senha.isEmpty()) {
            labelMensagem.setText("Preencha todos os campos!");
            return;
        }

        Usuario usuario = sistema.login(email, senha);
        
        if (usuario != null) {
            janela.setUsuarioLogado(usuario);
            limparCampos();
            janela.navegarPara("principal");
        } else {
            labelMensagem.setText("Email ou senha incorretos!");
            campoSenha.setText("");
        }
    }


    private void abrirCadastro() {
        JPanel painelCadastro = new JPanel(new GridLayout(4, 2, 5, 5));
        
        JTextField campoNome = new JTextField();
        JTextField campoEmailCad = new JTextField();
        JPasswordField campoSenhaCad = new JPasswordField();
        JPasswordField campoConfirmaSenha = new JPasswordField();

        painelCadastro.add(new JLabel("Nome:"));
        painelCadastro.add(campoNome);
        painelCadastro.add(new JLabel("Email:"));
        painelCadastro.add(campoEmailCad);
        painelCadastro.add(new JLabel("Senha:"));
        painelCadastro.add(campoSenhaCad);
        painelCadastro.add(new JLabel("Confirmar Senha:"));
        painelCadastro.add(campoConfirmaSenha);

        int resultado = JOptionPane.showConfirmDialog(
            this, 
            painelCadastro, 
            "Cadastrar Novo Usuario",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (resultado == JOptionPane.OK_OPTION) {
            String nome = campoNome.getText().trim();
            String email = campoEmailCad.getText().trim();
            String senha = new String(campoSenhaCad.getPassword());
            String confirmaSenha = new String(campoConfirmaSenha.getPassword());

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Preencha todos os campos!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!senha.equals(confirmaSenha)) {
                JOptionPane.showMessageDialog(this, 
                    "As senhas nao conferem!", 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                sistema.cadastrarUsuario(nome, email, senha);
                JOptionPane.showMessageDialog(this, 
                    "Usuario cadastrado com sucesso!\nFaca login para continuar.", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                campoEmail.setText(email);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, 
                    e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limparCampos() {
        campoEmail.setText("");
        campoSenha.setText("");
        labelMensagem.setText(" ");
}
}