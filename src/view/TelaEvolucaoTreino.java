package view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import crudBD.ExercicioCrudBD;
import crudBD.TreinoCrudBD;
import model.Exercicio;
import model.Treino;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class TelaEvolucaoTreino extends JFrame implements ActionListener {

    private JComboBox<String> comboExercicios;
    private JTable tabelaEvolucao;
    private JButton btnVoltar;
    private DefaultTableModel modelo;
    private int idUsuario;
    private TreinoCrudBD treinoCrudBD = new TreinoCrudBD();
    private ExercicioCrudBD exercicioCrudBD = new ExercicioCrudBD();
    private Map<String, List<Exercicio>> mapaEvolucao;

    public TelaEvolucaoTreino(int idUsuario) {
        super("Evolução de Exercícios");
        this.idUsuario = idUsuario;

        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Evolução de Carga, Séries e Repetições", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Carregar dados do DAO
        mapaEvolucao = exercicioCrudBD.listarEvolucaoPorUsuario(idUsuario);

        comboExercicios = new JComboBox<>();
        for (String nome : mapaEvolucao.keySet()) {
            comboExercicios.addItem(nome);
        }

        comboExercicios.addActionListener(this);

        JPanel painelTopo = new JPanel(new FlowLayout());
        painelTopo.add(new JLabel("Exercício:"));
        painelTopo.add(comboExercicios);
        add(painelTopo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"Data", "Treino", "Séries", "Repetições", "Carga"}, 0);
        tabelaEvolucao = new JTable(modelo);
        add(new JScrollPane(tabelaEvolucao), BorderLayout.CENTER);

        btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(this);
        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(btnVoltar);
        add(painelBotoes, BorderLayout.SOUTH);

        if (comboExercicios.getItemCount() > 0) {
            exibirEvolucao(comboExercicios.getSelectedItem().toString());
        }
    }

    private void exibirEvolucao(String nomeExercicio) {
        modelo.setRowCount(0);
        List<Exercicio> lista = mapaEvolucao.get(nomeExercicio);

        // Ordenar por data do treino
        lista.sort(Comparator.comparing(e -> {
            Treino t = treinoCrudBD.listarPorUsuario(idUsuario).stream()
                .filter(tr -> tr.getId() == e.getIdTreino()).findFirst().orElse(null);
            return t != null ? t.getDataInicio() : null;
        }));

        for (Exercicio e : lista) {
            Treino t = treinoCrudBD.listarPorUsuario(idUsuario).stream()
                    .filter(tr -> tr.getId() == e.getIdTreino()).findFirst().orElse(null);

            if (t != null) {
                modelo.addRow(new Object[]{
                    t.getDataInicio(), t.getNome(), e.getSeries(), e.getRepeticoes(), e.getCarga()
                });
            }
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == comboExercicios) {
            String selecionado = comboExercicios.getSelectedItem().toString();
            exibirEvolucao(selecionado);
        } else if (e.getSource() == btnVoltar) {
            dispose();
        }
    }
}
