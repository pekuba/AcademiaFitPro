package view;
import javax.swing.*;

import crudBD.UsuarioCrudBD;
import model.Usuario;

import java.awt.*;
import java.awt.event.*;

public class TelaCadastroUsuario extends JFrame implements ActionListener {

    private JTextField txtNome, txtPeso, txtAltura, txtDias;
    private JPasswordField txtSenha;
    private JComboBox<String> comboMeta;
    private JButton btnSalvar, btnVoltar;

    public TelaCadastroUsuario() {
        super("Cadastro de Usuário");

        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Cadastrar Usuário", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridLayout(6, 2, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        painelCampos.add(new JLabel("Nome Completo:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        painelCampos.add(txtSenha);

        painelCampos.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        painelCampos.add(txtPeso);

        painelCampos.add(new JLabel("Altura (m):"));
        txtAltura = new JTextField();
        painelCampos.add(txtAltura);

        painelCampos.add(new JLabel("Dias de treino/semana:"));
        txtDias = new JTextField();
        painelCampos.add(txtDias);

        painelCampos.add(new JLabel("Meta:"));
        comboMeta = new JComboBox<>(new String[]{
            "Emagrecimento", "Hipertrofia", "Resistência", "Definição", "Manutenção"
        });
        painelCampos.add(comboMeta);

        container.add(painelCampos, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        btnSalvar = new JButton("Salvar");
        btnVoltar = new JButton("Voltar");

        btnSalvar.addActionListener(this);
        btnVoltar.addActionListener(this);

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnVoltar);
        container.add(painelBotoes, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSalvar) {
            try {
                String nome = txtNome.getText().trim();
                String senha = new String(txtSenha.getPassword()).trim();
                double peso = Double.parseDouble(txtPeso.getText().trim());
                double altura = Double.parseDouble(txtAltura.getText().trim());
                int dias = Integer.parseInt(txtDias.getText().trim());
                String meta = comboMeta.getSelectedItem().toString();

                Usuario usuario = new Usuario(nome, senha, peso, altura, dias, meta);
                UsuarioCrudBD cBD = new UsuarioCrudBD();
                int idGerado = cBD.salvar(usuario);

                if (idGerado > 0) {
                    JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
                    dispose();
                    new MenuPrincipal(idGerado, nome).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar usuário.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro nos dados informados: " + ex.getMessage());
            }

        } else if (e.getSource() == btnVoltar) {
            dispose();
            new TelaInicial().setVisible(true);
        }
    }
}
