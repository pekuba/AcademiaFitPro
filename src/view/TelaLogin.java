package view;
import javax.swing.*;

import crudBD.UsuarioCrudBD;
import model.Usuario;

import java.awt.*;
import java.awt.event.*;

public class TelaLogin extends JFrame implements ActionListener {

    private JTextField txtNome;
    private JPasswordField txtSenha;
    private JButton btnEntrar, btnVoltar;

    public TelaLogin() {
        super("Login");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Entrar no Sistema", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        painelCampos.add(new JLabel("Nome Completo:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        painelCampos.add(txtSenha);

        container.add(painelCampos, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        btnEntrar = new JButton("Entrar");
        btnVoltar = new JButton("Voltar");

        btnEntrar.addActionListener(this);
        btnVoltar.addActionListener(this);

        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnVoltar);
        container.add(painelBotoes, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnEntrar) {
            String nome = txtNome.getText().trim();
            String senha = new String(txtSenha.getPassword()).trim();

            UsuarioCrudBD cBD = new UsuarioCrudBD();
            Usuario usuario = cBD.buscarPorNomeESenha(nome, senha);

            if (usuario != null) {
                JOptionPane.showMessageDialog(this, "Login realizado com sucesso!");
                dispose();
                new MenuPrincipal(usuario.getId(), usuario.getNome()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Nome ou senha incorretos.");
            }

        } else if (e.getSource() == btnVoltar) {
            dispose();
            new TelaInicial().setVisible(true);
        }
    }
}
