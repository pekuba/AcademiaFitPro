package view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import crudBD.ExercicioCrudBD;
import crudBD.TreinoCrudBD;
import model.Exercicio;
import model.Treino;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.List;

public class TelaRepetirTreino extends JFrame implements ActionListener {

    private JTable tabelaTreinos;
    private JButton btnRepetir, btnVoltar;
    private int idUsuario;
    private TreinoCrudBD treinoCrudBD = new TreinoCrudBD();
    private ExercicioCrudBD exercicioCrudBD = new ExercicioCrudBD();
    private List<Treino> treinos;

    public TelaRepetirTreino(int idUsuario) {
        super("Repetir Treino");
        this.idUsuario = idUsuario;

        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Selecione um treino para repetir", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nome", "Tipo", "Data"}, 0);
        tabelaTreinos = new JTable(modelo);

        treinos = treinoCrudBD.listarPorUsuario(idUsuario);
        for (Treino t : treinos) {
            modelo.addRow(new Object[]{t.getId(), t.getNome(), t.getTipo(), t.getDataInicio()});
        }

        add(new JScrollPane(tabelaTreinos), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        btnRepetir = new JButton("Escolher");
        btnVoltar = new JButton("Voltar");

        btnRepetir.addActionListener(this);
        btnVoltar.addActionListener(this);

        painelBotoes.add(btnRepetir);
        painelBotoes.add(btnVoltar);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnVoltar) {
            dispose();
        } else if (e.getSource() == btnRepetir) {
            int row = tabelaTreinos.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um treino primeiro.");
                return;
            }

            Treino original = treinos.get(row);
            Treino novo = new Treino(
                original.getNome(),
                original.getTipo(),
                original.getObservacoes(),
                LocalDate.now(),
                idUsuario
            );

            int novoId = treinoCrudBD.salvar(novo);

            if (novoId > 0) {
                List<Exercicio> exerciciosOriginais = exercicioCrudBD.listarPorTreino(original.getId());
                for (Exercicio ex : exerciciosOriginais) {
                    Exercicio copia = new Exercicio(
                        ex.getNome(),
                        ex.getGrupoMuscular(),
                        ex.getSeries(),
                        ex.getRepeticoes(),
                        ex.getCarga(),
                        novoId
                    );
                    exercicioCrudBD.salvar(copia);
                }
                JOptionPane.showMessageDialog(this, "Treino repetido com sucesso!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao repetir treino.");
            }
        }
    }
}
