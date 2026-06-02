package view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import crudBD.ExercicioCrudBD;
import crudBD.TreinoCrudBD;
import model.Exercicio;
import model.Treino;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class TelaModificarTreino extends JFrame implements ActionListener {

    private JTable tabelaExercicios;
    private JComboBox<Treino> comboTreinos;
    private JButton btnSalvarAlteracoes, btnVoltar;
    private DefaultTableModel modelo;
    private ExercicioCrudBD exercicioCrudBD = new ExercicioCrudBD();
    private TreinoCrudBD treinoCrudBD = new TreinoCrudBD();

    public TelaModificarTreino(int idUsuarioIgnorado) {
        super("Modificar Treino");

        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Modificar Exercícios do Treino", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel painelTopo = new JPanel(new FlowLayout());
        comboTreinos = new JComboBox<>();

        List<Treino> treinos = treinoCrudBD.listarPorUsuario(idUsuarioIgnorado);
        for (Treino t : treinos) {
            comboTreinos.addItem(t);
        }

        comboTreinos.addActionListener(e -> carregarExercicios());
        painelTopo.add(new JLabel("Selecionar Treino:"));
        painelTopo.add(comboTreinos);
        add(painelTopo, BorderLayout.NORTH);

        String[] colunas = {"ID", "Nome", "Grupo", "Séries", "Repetições", "Carga"};
        modelo = new DefaultTableModel(colunas, 0);
        tabelaExercicios = new JTable(modelo);
        add(new JScrollPane(tabelaExercicios), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        btnSalvarAlteracoes = new JButton("Salvar Alterações");
        btnVoltar = new JButton("Voltar");

        btnSalvarAlteracoes.addActionListener(this);
        btnVoltar.addActionListener(this);

        painelBotoes.add(btnSalvarAlteracoes);
        painelBotoes.add(btnVoltar);
        add(painelBotoes, BorderLayout.SOUTH);

        if (comboTreinos.getItemCount() > 0) {
            carregarExercicios();
        }
    }

    private void carregarExercicios() {
        modelo.setRowCount(0);
        Treino treinoSelecionado = (Treino) comboTreinos.getSelectedItem();
        if (treinoSelecionado != null) {
            List<Exercicio> lista = exercicioCrudBD.listarPorTreino(treinoSelecionado.getId());
            for (Exercicio ex : lista) {
                modelo.addRow(new Object[]{
                    ex.getId(), ex.getNome(), ex.getGrupoMuscular(),
                    ex.getSeries(), ex.getRepeticoes(), ex.getCarga()
                });
            }
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnVoltar) {
            dispose();
        } else if (e.getSource() == btnSalvarAlteracoes) {
            try {
                for (int i = 0; i < modelo.getRowCount(); i++) {
                    int id = Integer.parseInt(modelo.getValueAt(i, 0).toString());
                    String nome = modelo.getValueAt(i, 1).toString();
                    String grupo = modelo.getValueAt(i, 2).toString();
                    int series = Integer.parseInt(modelo.getValueAt(i, 3).toString());
                    int rep = Integer.parseInt(modelo.getValueAt(i, 4).toString());
                    double carga = Double.parseDouble(modelo.getValueAt(i, 5).toString());

                    Exercicio atualizado = new Exercicio(id, nome, grupo, series, rep, carga, 0);
                    exercicioCrudBD.atualizar(atualizado);
                }
                JOptionPane.showMessageDialog(this, "Alterações salvas com sucesso!");
                carregarExercicios();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar alterações: " + ex.getMessage());
            }
        }
    }
}
