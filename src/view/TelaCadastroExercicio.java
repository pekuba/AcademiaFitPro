package view;
import javax.swing.*;

import crudBD.ExercicioCrudBD;
import model.Exercicio;

import java.awt.*;
import java.awt.event.*;

public class TelaCadastroExercicio extends JFrame implements ActionListener {

    private JTextField txtNome, txtCarga;
    private JComboBox<String> comboGrupoMuscular;
    private JComboBox<Integer> comboSeries, comboRepeticoes;
    private JButton btnSalvar, btnVoltar;
    private int idTreino;

    public TelaCadastroExercicio(int idTreino) {
        super("Cadastro de Exercício");
        this.idTreino = idTreino;

        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Cadastrar Exercício", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        container.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        painelCampos.add(new JLabel("Nome do Exercício:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Grupo Muscular:"));
        comboGrupoMuscular = new JComboBox<>(new String[]{
            "Peito", "Costas", "Pernas", "Ombro", "Bíceps", "Tríceps", "Abdômen"
        });
        painelCampos.add(comboGrupoMuscular);

        painelCampos.add(new JLabel("Séries:"));
        comboSeries = new JComboBox<>();
        for (int i = 1; i <= 6; i++) comboSeries.addItem(i);
        painelCampos.add(comboSeries);

        painelCampos.add(new JLabel("Repetições:"));
        comboRepeticoes = new JComboBox<>();
        for (int i = 1; i <= 20; i++) comboRepeticoes.addItem(i);
        painelCampos.add(comboRepeticoes);

        painelCampos.add(new JLabel("Carga (kg):"));
        txtCarga = new JTextField();
        painelCampos.add(txtCarga);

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
                String grupo = comboGrupoMuscular.getSelectedItem().toString();
                int series = (int) comboSeries.getSelectedItem();
                int repeticoes = (int) comboRepeticoes.getSelectedItem();
                double carga = Double.parseDouble(txtCarga.getText().trim());

                Exercicio exercicio = new Exercicio(nome, grupo, series, repeticoes, carga, idTreino);
                ExercicioCrudBD cBD = new ExercicioCrudBD();
                int idGerado = cBD.salvar(exercicio);

                if (idGerado > 0) {
                    JOptionPane.showMessageDialog(this, "Exercício cadastrado com sucesso!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar exercício.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifique os campos numéricos.");
            }

        } else if (e.getSource() == btnVoltar) {
            dispose();
        }
    }
}
