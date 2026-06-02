package view;
import javax.swing.*;

import crudBD.ExercicioCrudBD;
import crudBD.TreinoCrudBD;
import model.Exercicio;
import model.Treino;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TelaCadastroTreino extends JFrame implements ActionListener {

    private JTextField txtNome, txtDataInicio, txtCarga, txtExNome;
    private JComboBox<String> comboTipo, comboGrupo;
    private JComboBox<Integer> comboSeries, comboRepeticoes;
    private JTextArea txtObservacoes;
    private JButton btnSalvarTreino, btnSalvarExercicio, btnFinalizar, btnVoltar;
    private JPanel painelExercicios;
    private int idUsuario, idTreinoGerado;

    public TelaCadastroTreino(int idUsuario) {
        super("Cadastro de Treino + Exercícios");
        this.idUsuario = idUsuario;

        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel principal
        JPanel painelTreino = new JPanel(new GridLayout(6, 3, 5, 5));
        painelTreino.setBorder(BorderFactory.createTitledBorder("Dados do Treino"));

        painelTreino.add(new JLabel("Nome do Treino:"));
        txtNome = new JTextField();
        painelTreino.add(txtNome);

        painelTreino.add(new JLabel("Tipo de Treino:"));
        comboTipo = new JComboBox<>(new String[]{"Hipertrofia", "Resistência", "Emagrecimento", "Funcional", "Reabilitação"});
        painelTreino.add(comboTipo);

        painelTreino.add(new JLabel("Observações:"));
        txtObservacoes = new JTextArea(2, 20);
        JScrollPane scroll = new JScrollPane(txtObservacoes);
        painelTreino.add(scroll);

        painelTreino.add(new JLabel("Data de Início (AAAA-MM-DD):"));
        txtDataInicio = new JTextField();
        painelTreino.add(txtDataInicio);

        btnSalvarTreino = new JButton("Salvar Treino");
        btnSalvarTreino.addActionListener(this);
        painelTreino.add(btnSalvarTreino);  

        btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(this);
        painelTreino.add(btnVoltar);

        add(painelTreino, BorderLayout.NORTH);

        // Painel de exercícios (inicialmente desabilitado)
        painelExercicios = new JPanel(new GridLayout(6, 2, 5, 5));
        painelExercicios.setBorder(BorderFactory.createTitledBorder("Cadastrar Exercício"));
        painelExercicios.setVisible(false);

        painelExercicios.add(new JLabel("Nome do Exercício:"));
        txtExNome = new JTextField();
        painelExercicios.add(txtExNome);

        painelExercicios.add(new JLabel("Grupo Muscular:"));
        comboGrupo = new JComboBox<>(new String[]{"Peito", "Costas", "Pernas", "Ombro", "Bíceps", "Tríceps", "Abdômen"});
        painelExercicios.add(comboGrupo);

        painelExercicios.add(new JLabel("Séries:"));
        comboSeries = new JComboBox<>();
        for (int i = 1; i <= 6; i++) comboSeries.addItem(i);
        painelExercicios.add(comboSeries);

        painelExercicios.add(new JLabel("Repetições:"));
        comboRepeticoes = new JComboBox<>();
        for (int i = 1; i <= 20; i++) comboRepeticoes.addItem(i);
        painelExercicios.add(comboRepeticoes);

        painelExercicios.add(new JLabel("Carga (kg):"));
        txtCarga = new JTextField();
        painelExercicios.add(txtCarga);

        btnSalvarExercicio = new JButton("Salvar Exercício");
        btnSalvarExercicio.addActionListener(this);
        painelExercicios.add(btnSalvarExercicio);

        btnFinalizar = new JButton("Finalizar Treino");
        btnFinalizar.addActionListener(this);
        painelExercicios.add(btnFinalizar);

        add(painelExercicios, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSalvarTreino) {
            try {
                String nome = txtNome.getText().trim();
                String tipo = comboTipo.getSelectedItem().toString();
                String obs = txtObservacoes.getText().trim();
                LocalDate data = LocalDate.parse(txtDataInicio.getText().trim());

                Treino treino = new Treino(nome, tipo, obs, data, idUsuario);
                TreinoCrudBD dao = new TreinoCrudBD();
                idTreinoGerado = dao.salvar(treino);

                if (idTreinoGerado > 0) {
                    JOptionPane.showMessageDialog(this, "Treino salvo! Agora cadastre os exercícios.");
                    painelExercicios.setVisible(true);
                    btnSalvarTreino.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar treino.");
                }

            } catch (DateTimeParseException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifique os dados do treino.");
            }
        } else if (e.getSource() == btnSalvarExercicio) {
            try {
                String nome = txtExNome.getText().trim();
                String grupo = comboGrupo.getSelectedItem().toString();
                int series = (int) comboSeries.getSelectedItem();
                int repeticoes = (int) comboRepeticoes.getSelectedItem();
                double carga = Double.parseDouble(txtCarga.getText().trim());

                Exercicio ex = new Exercicio(nome, grupo, series, repeticoes, carga, idTreinoGerado);
                ExercicioCrudBD cBD = new ExercicioCrudBD();
                int id = cBD.salvar(ex);

                if (id > 0) {
                    JOptionPane.showMessageDialog(this, "Exercício adicionado ao treino!");
                    txtExNome.setText("");
                    txtCarga.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar exercício.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifique os dados do exercício.");
            }
        } else if (e.getSource() == btnFinalizar) {
            dispose();
        } else if(e.getSource() == btnVoltar){
            dispose();
            
        }
    }
}
