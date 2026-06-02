package view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import crudBD.AvaliacaoFisicaCrudBD;
import crudBD.TreinoCrudBD;
import model.AvaliacaoFisica;
import model.Treino;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class TelaHistorico extends JFrame implements ActionListener {

    private JTable tabelaTreinos, tabelaAvaliacoes;
    private JButton btnVoltar;

    public TelaHistorico(int idUsuario) {
        super("Histórico de Treinos e Avaliações");

        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Histórico do Aluno", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel painelTabelas = new JPanel(new GridLayout(2, 1, 10, 10));
        painelTabelas.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Tabela de Treinos
        String[] colunasTreino = { "ID", "Nome", "Tipo", "Data", "Observações" };
        DefaultTableModel modeloTreino = new DefaultTableModel(colunasTreino, 0);
        tabelaTreinos = new JTable(modeloTreino);

        TreinoCrudBD treinoCrudBD = new TreinoCrudBD();
        List<Treino> treinos = treinoCrudBD.listarPorUsuario(idUsuario);
        for (Treino t : treinos) {
            modeloTreino.addRow(new Object[]{
                t.getId(), t.getNome(), t.getTipo(), t.getDataInicio(), t.getObservacoes()
            });
        }

        // Tabela de Avaliações
        String[] colunasAv = { "ID", "Peso (kg)", "Altura (m)", "% Gordura", "Data" };
        DefaultTableModel modeloAv = new DefaultTableModel(colunasAv, 0);
        tabelaAvaliacoes = new JTable(modeloAv);

        AvaliacaoFisicaCrudBD avCrudBD = new AvaliacaoFisicaCrudBD();
        List<AvaliacaoFisica> avaliacoes = avCrudBD.listarPorUsuario(idUsuario);
        for (AvaliacaoFisica a : avaliacoes) {
            modeloAv.addRow(new Object[]{
                a.getId(), a.getPeso(), a.getAltura(), a.getPercentualGordura(), a.getDataAvaliacao()
            });
        }

        painelTabelas.add(new JScrollPane(tabelaTreinos));
        painelTabelas.add(new JScrollPane(tabelaAvaliacoes));
        add(painelTabelas, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(this);
        painelBotoes.add(btnVoltar);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnVoltar) {
            dispose();
        }
    }
}
