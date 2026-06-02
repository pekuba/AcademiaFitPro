package view;
import javax.swing.*;

import crudBD.AvaliacaoFisicaCrudBD;
import model.AvaliacaoFisica;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TelaAvaliacaoFisica extends JFrame implements ActionListener {

    private JTextField txtPeso, txtAltura, txtPercentual, txtData;
    private JButton btnSalvar, btnVoltar;
    private int idUsuario;

    public TelaAvaliacaoFisica(int idUsuario) {
        super("Avaliação Física");
        this.idUsuario = idUsuario;

        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Registrar Avaliação Física", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        painelCampos.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        painelCampos.add(txtPeso);

        painelCampos.add(new JLabel("Altura (m):"));
        txtAltura = new JTextField();
        painelCampos.add(txtAltura);

        painelCampos.add(new JLabel("Percentual de Gordura (%):"));
        txtPercentual = new JTextField();
        painelCampos.add(txtPercentual);

        painelCampos.add(new JLabel("Data (AAAA-MM-DD):"));
        txtData = new JTextField();
        painelCampos.add(txtData);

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
                double peso = Double.parseDouble(txtPeso.getText().trim());
                double altura = Double.parseDouble(txtAltura.getText().trim());
                double percentual = Double.parseDouble(txtPercentual.getText().trim());
                LocalDate data = LocalDate.parse(txtData.getText().trim());

                AvaliacaoFisica av = new AvaliacaoFisica(0, idUsuario, peso, altura, percentual, data);
                AvaliacaoFisicaCrudBD cBD = new AvaliacaoFisicaCrudBD();
                int idGerado = cBD.salvar(av);

                if (idGerado > 0) {
                    JOptionPane.showMessageDialog(this, "Avaliação registrada com sucesso!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao registrar avaliação.");
                }

            } catch (NumberFormatException | DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Verifique os campos numéricos e a data (AAAA-MM-DD).");
            }

        } else if (e.getSource() == btnVoltar) {
            dispose();
        }
    }
}
