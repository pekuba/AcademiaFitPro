package view;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;

public class TelaInicial extends JFrame implements ActionListener {

    private JButton btnCadastro, btnLogin, btnSobre;
    private JLabel lblTitulo;

    public TelaInicial() {
        super("AcademiaFitPro");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        lblTitulo = new JLabel("AcademiaFitPro", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        btnCadastro = new JButton("Criar Cadastro");
        btnLogin = new JButton("Fazer Login");
        btnSobre = new JButton("Sobre o Aplicativo");

        btnCadastro.addActionListener(this);
        btnLogin.addActionListener(this);
        btnSobre.addActionListener(this);

        painelBotoes.add(btnCadastro);
        painelBotoes.add(btnLogin);
        painelBotoes.add(btnSobre);

        container.add(painelBotoes, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCadastro) {
            new TelaCadastroUsuario().setVisible(true);
            dispose();
        } else if (e.getSource() == btnLogin) {
            new TelaLogin().setVisible(true);
            dispose();
        } else if (e.getSource() == btnSobre) {
            JOptionPane.showMessageDialog(this,
                "Sistema de Academia - AcademiaFitPro\nAplicativo com intuito amalisar evolução nos treinos\nDesenvolvido por Pedro Kuba e Gabriel Coutinho",
                "Sobre", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
