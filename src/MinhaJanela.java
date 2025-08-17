package src;
import javax.swing.*;

import java.awt.*;

public class MinhaJanela extends JFrame {
    private JList<Game> listaGames;
    private JTextArea areaCarrinho;
    private JTextArea areaDetalhes;
    private Cliente clienteAtual;
    private DefaultListModel<Game> modeloLista;
    private JLabel labelSaldo;

    public MinhaJanela() {
        // Configuração da janela
        setTitle("Loja de Games - Java OOP");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Inicialização do cliente
        clienteAtual = new Cliente("Usuário", "usuario@email.com", 500.0);

        // Inicialização dos componentes
        inicializarComponentes();

        // Adiciona alguns games à lista
        criarGamesIniciais();

        // Exibe a janela
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void inicializarComponentes() {
        // Painel de informações do cliente
        JPanel painelCliente = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel labelCliente = new JLabel("Cliente: " + clienteAtual.getNome());
        labelSaldo = new JLabel("Saldo: R$ " + String.format("%.2f", clienteAtual.getSaldo()));
        painelCliente.add(labelCliente);
        painelCliente.add(labelSaldo);

        // Lista de games disponíveis
        modeloLista = new DefaultListModel<>();
        listaGames = new JList<>(modeloLista);
        listaGames.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaGames.addListSelectionListener(e -> atualizarDetalhesGame());
        JScrollPane scrollLista = new JScrollPane(listaGames);
        scrollLista.setPreferredSize(new Dimension(350, 400));

        // Painel de detalhes do game selecionado
        JPanel painelDetalhes = new JPanel(new BorderLayout());
        painelDetalhes.setBorder(BorderFactory.createTitledBorder("Detalhes do Game"));
        painelDetalhes.setPreferredSize(new Dimension(250, 200));
        
        areaDetalhes = new JTextArea(8, 25);
        areaDetalhes.setEditable(false);
        areaDetalhes.setLineWrap(true);
        areaDetalhes.setWrapStyleWord(true);
        JScrollPane scrollDetalhes = new JScrollPane(areaDetalhes);
        painelDetalhes.add(scrollDetalhes, BorderLayout.CENTER);

        // Botão de compra
        JButton btnComprar = new JButton("Comprar Game");
        btnComprar.setFont(new Font("Arial", Font.BOLD, 14));
        btnComprar.addActionListener(e -> comprarGameSelecionado());

        // Área do carrinho
        areaCarrinho = new JTextArea(10, 30);
        areaCarrinho.setEditable(false);
        areaCarrinho.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollCarrinho = new JScrollPane(areaCarrinho);

        // Organização do layout
        JPanel painelEsquerda = new JPanel(new BorderLayout());
        painelEsquerda.add(new JLabel("Games Disponíveis:"), BorderLayout.NORTH);
        painelEsquerda.add(scrollLista, BorderLayout.CENTER);

        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.add(painelDetalhes, BorderLayout.NORTH);
        JPanel painelBotao = new JPanel(new FlowLayout());
        painelBotao.add(btnComprar);
        painelCentro.add(painelBotao, BorderLayout.CENTER);

        JPanel painelDireita = new JPanel(new BorderLayout());
        painelDireita.add(new JLabel("Seu Carrinho:"), BorderLayout.NORTH);
        painelDireita.add(scrollCarrinho, BorderLayout.CENTER);

        // Adiciona os painéis à janela
        add(painelCliente, BorderLayout.NORTH);
        add(painelEsquerda, BorderLayout.WEST);
        add(painelCentro, BorderLayout.CENTER);
        add(painelDireita, BorderLayout.EAST);
    }

    private void criarGamesIniciais() {
        // Cria alguns games de exemplo e adiciona à lista
        modeloLista.addElement(new Game("Minecraft", 89.90, "Aventura", 10));
        modeloLista.addElement(new Game("FIFA 24", 299.90, "Esporte", 0));
        modeloLista.addElement(new Game("The Sims 4", 129.90, "Simulação", 12));
        modeloLista.addElement(new Game("Grand Theft Auto V", 149.90, "Ação", 18));
        modeloLista.addElement(new Game("Fortnite", 0.0, "Battle Royale", 12));
        modeloLista.addElement(new Game("Red Dead Redemption 2", 199.90, "Ação/Aventura", 18));
        modeloLista.addElement(new Game("Cyberpunk 2077", 249.90, "RPG", 18));
        modeloLista.addElement(new Game("Call of Duty: Warzone", 0.0, "FPS", 16));
        modeloLista.addElement(new Game("League of Legends", 0.0, "MOBA", 12));
        modeloLista.addElement(new Game("Valorant", 0.0, "FPS Tático", 12));
    }

    private void comprarGameSelecionado() {
        // Obtém o game selecionado
        Game gameSelecionado = listaGames.getSelectedValue();
        if (gameSelecionado == null) {
            JOptionPane.showMessageDialog(
                this,
                "Selecione um game para comprar",
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Tenta comprar o game
        boolean compraRealizada = clienteAtual.comprarGame(gameSelecionado);
        if (compraRealizada) {
            JOptionPane.showMessageDialog(
                this,
                "Game " + gameSelecionado.getNome() + " comprado com sucesso!",
                "Compra Realizada",
                JOptionPane.INFORMATION_MESSAGE
            );
            atualizarCarrinho();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Saldo insuficiente para comprar " + gameSelecionado.getNome(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void atualizarCarrinho() {
        areaCarrinho.setText("");

        // Adiciona cada game comprado à área de texto
        for (Game game : clienteAtual.getGamesComprados()) {
            areaCarrinho.append(game.getNome() + " - R$ " + String.format("%.2f", game.getPreco()) + "\n");
        }

        // Adiciona o saldo atual
        areaCarrinho.append("\nSaldo restante: R$ " + String.format("%.2f", clienteAtual.getSaldo()));

        // Atualiza label do saldo no topo
        labelSaldo.setText("Saldo: R$ " + String.format("%.2f", clienteAtual.getSaldo()));
    }
    
    private void atualizarDetalhesGame() {
        Game gameSelecionado = listaGames.getSelectedValue();
        if (gameSelecionado != null) {
            areaDetalhes.setText("Nome: " + gameSelecionado.getNome() + "\n" +
                               "Preço: R$ " + String.format("%.2f", gameSelecionado.getPreco()) + "\n" +
                               "Categoria: " + gameSelecionado.getCategoria() + "\n" +
                               "Classificação: " + gameSelecionado.getClassificacao() + " anos\n" +
                               "Status: " + (gameSelecionado.getPreco() == 0.0 ? "GRATUITO" : "PAGO"));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MinhaJanela::new);
    }
}