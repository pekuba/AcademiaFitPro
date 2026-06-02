package view;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;

public class MenuPrincipal extends JFrame implements ActionListener {

    private JButton btnCadastrarTreino, btnModificarTreino, btnAvaliacoes, btnHistorico, btnRepetirTreino, btnEvolucao, btnSobre, btnSair;
    private JLabel lblTitulo;
    private int idUsuario;

    public MenuPrincipal(int idUsuario, String nomeUsuario) {
        super("AcademiaFitPro - Menu Principal");
        this.idUsuario = idUsuario;

        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        lblTitulo = new JLabel("Bem-vindo, " + nomeUsuario + "!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(8, 1, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        btnCadastrarTreino = new JButton("Cadastrar Treino");
        btnModificarTreino = new JButton("Modificar Treino");
        btnAvaliacoes = new JButton("Avaliações (Evolução)");
        btnHistorico = new JButton("Histórico de Treinos");
        btnRepetirTreino = new JButton("Escolher treino do dia");
        btnEvolucao = new JButton("Ver Evolução");
        btnSobre = new JButton("Como Usar o Aplicativo");
        btnSair = new JButton("Sair");

        btnCadastrarTreino.addActionListener(this);
        btnModificarTreino.addActionListener(this);
        btnAvaliacoes.addActionListener(this);
        btnHistorico.addActionListener(this);
        btnRepetirTreino.addActionListener(this);
        btnEvolucao.addActionListener(this);
        btnSobre.addActionListener(this);
        btnSair.addActionListener(this);

        painelBotoes.add(btnCadastrarTreino);
        painelBotoes.add(btnModificarTreino);
        painelBotoes.add(btnAvaliacoes);
        painelBotoes.add(btnHistorico);
        painelBotoes.add(btnRepetirTreino);
        painelBotoes.add(btnEvolucao);
        painelBotoes.add(btnSobre);
        painelBotoes.add(btnSair);

        container.add(painelBotoes, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCadastrarTreino) {
            new TelaCadastroTreino(idUsuario).setVisible(true);
        } else if (e.getSource() == btnModificarTreino) {
            new TelaModificarTreino(idUsuario).setVisible(true);
        } else if (e.getSource() == btnAvaliacoes) {
            new TelaAvaliacaoFisica(idUsuario).setVisible(true);
        } else if (e.getSource() == btnHistorico) {
            new TelaHistorico(idUsuario).setVisible(true);
        } else if (e.getSource() == btnRepetirTreino) {
            new TelaRepetirTreino(idUsuario).setVisible(true);
        } else if (e.getSource() == btnEvolucao) {
            new TelaEvolucaoTreino(idUsuario).setVisible(true);
        } else if (e.getSource() == btnSobre) {
            JOptionPane.showMessageDialog(this,
                "COMO USAR O APLICATIVO - AcademiaFitPro\n\n" +
                "1° Clique em 'Cadastrar Treino' para criar um novo treino.\n" +
                "    ➤ Insira nome, tipo, observações e data.\n" +
                "    ➤ Em seguida, adicione os exercícios (nome, grupo, séries...)\n\n" +
                "2° Caso queiramodificar seu treino clique em 'Modificar Treino' para editar os exercícios de um treino já criado.\n" +
                "    ➤ Escolha o treino pelo nome, edite os dados na tabela e salve.\n\n" +
                "3° Quando fizer avaliações do seu corpo clique em 'Avaliações (Evolução)' para registrar peso, altura e gordura corporal.\n" +
                "    ➤ Isso ajuda a acompanhar o progresso físico ao longo do tempo.\n\n" +
                "4° Caso queira ver ser histórico de treino clique em 'Histórico de Treinos' para visualizar tudo que já foi cadastrado.\n\n" +
                "5° Caso for fazer um treino já existente não precisa criar outro, apenas clique em 'Repetir Treino' para duplicar um treino existente e reutilizá-lo.\n\n" +
                "Todos os dados são salvos automaticamente no banco de dados MySQL.\n",
                "Como Usar o Aplicativo", JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == btnSair) {
            dispose();
            new TelaInicial().setVisible(true);
        }
    }
}

/* "COMO USAR O APLICATIVO - AcademiaFitPro\n\n" +
                "1° Clique em 'Cadastrar Treino' para criar um novo treino.\n" +
                "    ➤ Insira nome, tipo, observações e data.\n" +
                "    ➤ Em seguida, adicione os exercícios (nome, grupo, séries...)\n\n" +
                "2° Caso queiramodificar seu treino clique em 'Modificar Treino' para editar os exercícios de um treino já criado.\n" +
                "    ➤ Escolha o treino pelo nome, edite os dados na tabela e salve.\n\n" +
                "3° Quando fizer avaliações do seu corpo clique em 'Avaliações (Evolução)' para registrar peso, altura e gordura corporal.\n" +
                "    ➤ Isso ajuda a acompanhar o progresso físico ao longo do tempo.\n\n" +
                "4° Caso queira ver ser histórico de treino clique em 'Histórico de Treinos' para visualizar tudo que já foi cadastrado.\n\n" +
                "5° Caso for fazer um treino já existente não precisa criar outro, apenas clique em 'Repetir Treino' para duplicar um treino existente e reutilizá-lo.\n\n" +
                "Todos os dados são salvos automaticamente no banco de dados MySQL.\n",
                "Como Usar o Aplicativo", JOptionPane.INFORMATION_MESSAGE*/