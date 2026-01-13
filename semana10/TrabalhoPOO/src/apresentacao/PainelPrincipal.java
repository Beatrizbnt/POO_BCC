package apresentacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import javax.swing.filechooser.FileNameExtensionFilter;
import dados.*;
import negocio.Sistema;
import persistencia.MusicaDAO;
import java.util.ArrayList;
import java.util.List;

public class PainelPrincipal extends JPanel {
    private JanelaPrincipal janela;
    private Sistema sistema;
    
    private JTabbedPane abas;
    private JTable tabelaMusicas;
    private JTable tabelaArtistas;
    private JTable tabelaPlaylists;
    private JTable tabelaFavoritas;
    private DefaultTableModel modeloMusicas;
    private DefaultTableModel modeloArtistas;
    private DefaultTableModel modeloPlaylists;
    private DefaultTableModel modeloFavoritas;
    
    private JLabel labelUsuario;

    public PainelPrincipal(JanelaPrincipal janela, Sistema sistema) {
        this.janela = janela;
        this.sistema = sistema;
        
        setLayout(new BorderLayout());
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        labelUsuario = new JLabel();
        labelUsuario.setFont(new Font("Arial", Font.BOLD, 14));
        painelSuperior.add(labelUsuario, BorderLayout.WEST);
        
        JButton botaoSair = new JButton("Sair");
        botaoSair.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Deseja realmente sair?",
                "Confirmar Saída",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                janela.setUsuarioLogado(null);
                janela.navegarPara("login");
            }
        });
        painelSuperior.add(botaoSair, BorderLayout.EAST);
        
        add(painelSuperior, BorderLayout.NORTH);

        abas = new JTabbedPane();
        
        abas.addTab("Músicas", criarPainelMusicas());
        abas.addTab("Artistas", criarPainelArtistas());
        abas.addTab("Minhas Playlists", criarPainelPlaylists());
        abas.addTab("Favoritas", criarPainelFavoritas());
        
        add(abas, BorderLayout.CENTER);
    }

    private JPanel criarPainelMusicas() {
        JPanel painel = new JPanel(new BorderLayout());
        
        String[] colunas = {"Título", "Artistas", "Duração (s)"};
        modeloMusicas = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaMusicas = new JTable(modeloMusicas);
        tabelaMusicas.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabelaMusicas);
        painel.add(scroll, BorderLayout.CENTER);
        
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        JButton botaoAdicionar = new JButton("➕ Adicionar Música");
        botaoAdicionar.addActionListener(e -> adicionarMusica());
        painelBotoes.add(botaoAdicionar);
        
        JButton botaoTocar = new JButton("▶️ Tocar Preview");
        botaoTocar.addActionListener(e -> tocarMusicaSelecionada());
        painelBotoes.add(botaoTocar);
        
        JButton botaoFavoritar = new JButton("❤️ Favoritar");
        botaoFavoritar.addActionListener(e -> favoritarMusica());
        painelBotoes.add(botaoFavoritar);
        
        painel.add(painelBotoes, BorderLayout.SOUTH);
        
        return painel;
    }

    private JPanel criarPainelArtistas() {
        JPanel painel = new JPanel(new BorderLayout());
        
        String[] colunas = {"Nome"};
        modeloArtistas = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaArtistas = new JTable(modeloArtistas);
        tabelaArtistas.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabelaArtistas);
        painel.add(scroll, BorderLayout.CENTER);
        
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        JButton botaoAdicionar = new JButton("➕ Adicionar Artista");
        botaoAdicionar.addActionListener(e -> adicionarArtista());
        painelBotoes.add(botaoAdicionar);
        
        painel.add(painelBotoes, BorderLayout.SOUTH);
        
        return painel;
    }

    private JPanel criarPainelPlaylists() {
        JPanel painel = new JPanel(new BorderLayout());
        
        String[] colunas = {"Nome", "Quantidade de Músicas"};
        modeloPlaylists = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaPlaylists = new JTable(modeloPlaylists);
        tabelaPlaylists.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabelaPlaylists);
        painel.add(scroll, BorderLayout.CENTER);
        
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        JButton botaoCriar = new JButton("➕ Nova Playlist");
        botaoCriar.addActionListener(e -> criarPlaylist());
        painelBotoes.add(botaoCriar);
        
        JButton botaoAdicionar = new JButton("🎵 Adicionar Música");
        botaoAdicionar.addActionListener(e -> adicionarMusicaPlaylist());
        painelBotoes.add(botaoAdicionar);
        
        JButton botaoVer = new JButton("👁️ Ver Músicas");
        botaoVer.addActionListener(e -> verMusicasPlaylist());
        painelBotoes.add(botaoVer);
        
        JButton botaoRemover = new JButton("🗑️ Remover Música");
        botaoRemover.addActionListener(e -> removerMusicaDaPlaylist());
        painelBotoes.add(botaoRemover);

        JButton botaoExcluir = new JButton("❌ Excluir Playlist");
        botaoExcluir.addActionListener(e -> excluirPlaylist());
        painelBotoes.add(botaoExcluir);
        
        painel.add(painelBotoes, BorderLayout.SOUTH);
        
        return painel;
    }

    private JPanel criarPainelFavoritas() {
        JPanel painel = new JPanel(new BorderLayout());
        
        String[] colunas = {"Título", "Artistas", "Duração (s)"};
        modeloFavoritas = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaFavoritas = new JTable(modeloFavoritas);
        tabelaFavoritas.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabelaFavoritas);
        painel.add(scroll, BorderLayout.CENTER);
        
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        JButton botaoTocar = new JButton("▶️ Tocar Preview");
        botaoTocar.addActionListener(e -> tocarFavorita());
        painelBotoes.add(botaoTocar);
        
        JButton botaoRemover = new JButton("💔 Desfavoritar");
        botaoRemover.addActionListener(e -> desfavoritarMusica());
        painelBotoes.add(botaoRemover);
        
        painel.add(painelBotoes, BorderLayout.SOUTH);
        
        return painel;
    }

    public void carregarDados() {
        Usuario usuario = janela.getUsuarioLogado();
        if (usuario != null) {
            labelUsuario.setText("Bem-vindo(a), " + usuario.getNome() + "!");
            atualizarTabelas();
        }
    }

    private void atualizarTabelas() {
        atualizarTabelaMusicas();
        atualizarTabelaArtistas();
        atualizarTabelaPlaylists();
        atualizarTabelaFavoritas();
    }

    private void atualizarTabelaMusicas() {
        modeloMusicas.setRowCount(0);
        for (Musica musica : sistema.listarMusicas()) {
            String artistas = musica.getArtistas().stream()
                .map(Artista::getNome)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Sem artista");
            modeloMusicas.addRow(new Object[]{
                musica.getTitulo(),
                artistas,
                musica.getDuracao()
            });
        }
    }

    private void atualizarTabelaArtistas() {
        modeloArtistas.setRowCount(0);
        for (Artista artista : sistema.listarArtistas()) {
            modeloArtistas.addRow(new Object[]{artista.getNome()});
        }
    }

    private void atualizarTabelaPlaylists() {
        modeloPlaylists.setRowCount(0);
        Usuario usuario = janela.getUsuarioLogado();
        if (usuario != null && usuario.getPlaylists() != null) {
            for (Playlist playlist : usuario.getPlaylists()) {
                int qtd = playlist.getMusicas() != null ? playlist.getMusicas().size() : 0;
                modeloPlaylists.addRow(new Object[]{playlist.getNome(), qtd});
            }
        }
    }

    private void atualizarTabelaFavoritas() {
        modeloFavoritas.setRowCount(0);
        Usuario usuario = janela.getUsuarioLogado();
        if (usuario != null && usuario.getMusicasFavoritas() != null) {
            for (Musica musica : usuario.getMusicasFavoritas()) {
                String artistas = musica.getArtistas().stream()
                    .map(Artista::getNome)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Sem artista");
                modeloFavoritas.addRow(new Object[]{
                    musica.getTitulo(),
                    artistas,
                    musica.getDuracao()
                });
            }
        }
    }

    private void adicionarMusica() {
    try {
        JPanel painel = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField campoTitulo = new JTextField();
        JTextField campoDuracao = new JTextField();
        JButton botaoArquivo = new JButton("Selecionar MP3");
        JLabel labelArquivo = new JLabel("Nenhum arquivo selecionado");
        
        final String[] caminhoArquivo = {null};
        
        botaoArquivo.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("MP3 Files", "mp3"));
            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File arquivo = fileChooser.getSelectedFile();
                caminhoArquivo[0] = arquivo.getAbsolutePath();
                labelArquivo.setText(arquivo.getName());
            }
        });
        
        painel.add(new JLabel("Título:"));
        painel.add(campoTitulo);
        painel.add(new JLabel("Duração (segundos):"));
        painel.add(campoDuracao);
        painel.add(new JLabel("Arquivo MP3:"));
        painel.add(botaoArquivo);
        painel.add(new JLabel(""));
        painel.add(labelArquivo);
        
        int result = JOptionPane.showConfirmDialog(this, painel, "Adicionar Música", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String titulo = campoTitulo.getText().trim();
            String duracaoTexto = campoDuracao.getText().trim();
            
            if (titulo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "O título é obrigatório!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (duracaoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "A duração é obrigatória!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int duracao;
            try {
                duracao = Integer.parseInt(duracaoTexto);
            } catch (NumberFormatException e) {
                 JOptionPane.showMessageDialog(this, "Duração deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                 return;
            }

            Musica musica = new Musica(titulo, caminhoArquivo[0], duracao);
            
            List<Artista> artistasSelecionados = selecionarArtistas();
            musica.setArtistas(artistasSelecionados);
            
            try {
                sistema.cadastrarMusica(musica); 
                atualizarTabelaMusicas();
                JOptionPane.showMessageDialog(this, "Música adicionada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Não foi possível adicionar", JOptionPane.WARNING_MESSAGE);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
    private List<Artista> selecionarArtistas() {
        List<Artista> artistasSelecionados = new ArrayList<>();
        List<Artista> todosArtistas = sistema.listarArtistas();
        
        if (todosArtistas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre artistas primeiro!");
            return artistasSelecionados;
        }
        
        String[] nomes = todosArtistas.stream()
            .map(Artista::getNome)
            .toArray(String[]::new);
        
        JList<String> lista = new JList<>(nomes);
        lista.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
        int result = JOptionPane.showConfirmDialog(this, 
            new JScrollPane(lista), 
            "Selecione os Artistas (Ctrl+Click para múltiplos)", 
            JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            for (int index : lista.getSelectedIndices()) {
                artistasSelecionados.add(todosArtistas.get(index));
            }
        }
        
        return artistasSelecionados;
    }

    private void tocarMusicaSelecionada() {
        int linha = tabelaMusicas.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma música!");
            return;
        }
        
        Musica musica = sistema.listarMusicas().get(linha);
        sistema.tocarPreview(musica);
        JOptionPane.showMessageDialog(this, "Tocando preview de: " + musica.getTitulo());
    }

    private void favoritarMusica() {
    int linha = tabelaMusicas.getSelectedRow();
    if (linha < 0) {
        JOptionPane.showMessageDialog(this, "Selecione uma música para favoritar!", "Aviso", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    Musica musica = sistema.listarMusicas().get(linha);
    Usuario usuario = janela.getUsuarioLogado();
    
    try {
        sistema.adicionarFavorita(usuario, musica);
        atualizarTabelaFavoritas();
        JOptionPane.showMessageDialog(this, "Música adicionada aos favoritos! ❤️", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}

    private void desfavoritarMusica() {
        int linha = tabelaFavoritas.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma música!");
            return;
        }
        
        Usuario usuario = janela.getUsuarioLogado();
        Musica musica = usuario.getMusicasFavoritas().get(linha);
        
        sistema.removerFavorita(usuario, musica);
        atualizarTabelaFavoritas();
        JOptionPane.showMessageDialog(this, "Música removida dos favoritos!");
    }

    private void tocarFavorita() {
        int linha = tabelaFavoritas.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma música!");
            return;
        }
        
        Usuario usuario = janela.getUsuarioLogado();
        Musica musica = usuario.getMusicasFavoritas().get(linha);
        sistema.tocarPreview(musica);
        JOptionPane.showMessageDialog(this, "Tocando preview de: " + musica.getTitulo());
    }

    private void adicionarArtista() {
        JPanel painel = new JPanel(new GridLayout(0, 1, 5, 5));
        JTextField campoNome = new JTextField();
        
        painel.add(new JLabel("Nome do Artista:"));
        painel.add(campoNome);
        
        int result = JOptionPane.showConfirmDialog(this, painel, "Novo Artista", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String nome = campoNome.getText().trim();
            
            if (!nome.isEmpty()) {
                try {
                    sistema.cadastrarArtista(nome);
                    atualizarTabelaArtistas();
                    JOptionPane.showMessageDialog(this, "Artista cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "O nome não pode estar vazio!", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void criarPlaylist() {
        JPanel painel = new JPanel(new GridLayout(0, 1, 5, 5));
        JTextField campoNome = new JTextField();
        
        painel.add(new JLabel("Nome da Playlist:"));
        painel.add(campoNome);
        
        int result = JOptionPane.showConfirmDialog(this, painel, "Nova Playlist", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String nome = campoNome.getText().trim();
            
            if (!nome.isEmpty()) {
                try {
                    Usuario usuario = janela.getUsuarioLogado();
                    
                    sistema.criarPlaylist(nome, usuario);
                    
                    atualizarTabelaPlaylists();
                    
                    JOptionPane.showMessageDialog(this, "Playlist criada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Erro ao criar playlist: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "O nome da playlist não pode estar vazio!", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void excluirPlaylist() {
        int linha = tabelaPlaylists.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma playlist para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Usuario usuario = janela.getUsuarioLogado();
        Playlist playlist = usuario.getPlaylists().get(linha);
        
        int confirm = JOptionPane.showConfirmDialog(
            this, 
            "Tem certeza que deseja excluir a playlist '" + playlist.getNome() + "'?\nIsso apagará todas as músicas associadas a ela.", 
            "Excluir Playlist", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                sistema.removerPlaylist(playlist, usuario);
                atualizarTabelaPlaylists();
                JOptionPane.showMessageDialog(this, "Playlist excluída com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir playlist: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void adicionarMusicaPlaylist() {
        // 1. Valida se tem playlist selecionada
        int linhaPlaylist = tabelaPlaylists.getSelectedRow();
        if (linhaPlaylist < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma playlist na tabela para adicionar músicas!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // 2. Busca dados
        Usuario usuario = janela.getUsuarioLogado();
        Playlist playlist = usuario.getPlaylists().get(linhaPlaylist);
        List<Musica> todasMusicas = sistema.listarMusicas();
        
        if (todasMusicas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há músicas cadastradas no sistema.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Monta a Tabela de Seleção (igual à tabela principal)
        String[] colunas = {"Título", "Artistas", "Duração (s)"};
        DefaultTableModel modeloSelecao = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Musica m : todasMusicas) {
            String artistas = "Sem artista";
            if (m.getArtistas() != null && !m.getArtistas().isEmpty()) {
                artistas = m.getArtistas().stream()
                        .map(Artista::getNome)
                        .reduce((a, b) -> a + ", " + b)
                        .orElse("Sem artista");
            }
            modeloSelecao.addRow(new Object[]{ m.getTitulo(), artistas, m.getDuracao() });
        }

        JTable tabelaSelecao = new JTable(modeloSelecao);
        tabelaSelecao.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tabelaSelecao);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        // 4. Mostra o Diálogo com a Tabela
        int result = JOptionPane.showConfirmDialog(
            this, 
            scrollPane, 
            "Selecione a música para adicionar em: " + playlist.getNome(), 
            JOptionPane.OK_CANCEL_OPTION, 
            JOptionPane.PLAIN_MESSAGE
        );

        // 5. Processa a escolha
        if (result == JOptionPane.OK_OPTION) {
            int linhaSelecionada = tabelaSelecao.getSelectedRow();
            
            if (linhaSelecionada >= 0) {
                Musica musicaSelecionada = todasMusicas.get(linhaSelecionada);
                
                try {
                    // Tenta adicionar (o Sistema vai validar se já existe)
                    boolean sucesso = sistema.adicionarMusicaPlaylist(usuario, playlist.getNome(), musicaSelecionada);
                    
                    if (sucesso) {
                        atualizarTabelaPlaylists(); // Atualiza a contagem de músicas
                        JOptionPane.showMessageDialog(this, "Música adicionada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Nenhuma música foi selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void verMusicasPlaylist() {
        int linha = tabelaPlaylists.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma playlist na tabela para visualizar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Usuario usuario = janela.getUsuarioLogado();
        Playlist playlist = usuario.getPlaylists().get(linha);
        List<Musica> musicas = playlist.getMusicas();

        if (musicas == null || musicas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Esta playlist está vazia.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String[] colunas = {"Título", "Artistas", "Duração (s)"};
        DefaultTableModel modeloPopup = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        for (Musica musica : musicas) {
            String artistas = "Sem artista";
            if (musica.getArtistas() != null && !musica.getArtistas().isEmpty()) {
                artistas = musica.getArtistas().stream()
                    .map(Artista::getNome)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Sem artista");
            }

            modeloPopup.addRow(new Object[]{
                musica.getTitulo(),
                artistas,
                musica.getDuracao()
            });
        }

        JTable tabelaPopup = new JTable(modeloPopup);
        tabelaPopup.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tabelaPopup);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(
            this, 
            scrollPane, 
            "Músicas da Playlist: " + playlist.getNome(), 
            JOptionPane.PLAIN_MESSAGE
        );
    }

    private void removerMusicaDaPlaylist() {
        int linha = tabelaPlaylists.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma playlist!");
            return;
        }
        
        Usuario usuario = janela.getUsuarioLogado();
        Playlist playlist = usuario.getPlaylists().get(linha);
        
        if (playlist.getMusicas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "A playlist está vazia!");
            return;
        }
        
        String[] titulos = playlist.getMusicas().stream()
            .map(Musica::getTitulo)
            .toArray(String[]::new);
        
        String escolha = (String) JOptionPane.showInputDialog(this,
            "Selecione a música para remover:",
            "Remover da Playlist",
            JOptionPane.QUESTION_MESSAGE,
            null,
            titulos,
            titulos[0]);
        
        if (escolha != null) {
            Musica musica = playlist.getMusicas().stream()
                .filter(m -> m.getTitulo().equals(escolha))
                .findFirst()
                .orElse(null);
            
            if (musica != null) {
                sistema.removerMusicaPlaylist(usuario, playlist.getNome(), musica);
                atualizarTabelaPlaylists();
                JOptionPane.showMessageDialog(this, "Música removida da playlist!");
            }
        }
    }
}