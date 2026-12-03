package visao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PainelRematricula extends JFrame {

    private JTextField txtNome;
    private JTextField txtMatricula;
    private JComboBox<String> cbPeriodos;
    private JButton btnIniciar;
    private JButton btnMatricular;
    private JButton btnCancelarMatricula;
    private JButton btnConcluir;

    public PainelRematricula(){

        setTitle("Rematrícula semestral");
        setLayout(new BorderLayout(5,5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(700,550);


        JPanel painelMatricula = new JPanel(new GridLayout(2,1,5,0));

        JPanel linhaNome = new JPanel(new FlowLayout(FlowLayout.LEFT,8,8));

        linhaNome.add(new JLabel("Nome:      "));
        txtNome = new JTextField(12);
        linhaNome.add(txtNome);

        add(linhaNome, BorderLayout.NORTH);


        JPanel linhaMatricula = new JPanel(new FlowLayout(FlowLayout.LEFT,8,1));
        linhaMatricula.add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField(12);
        linhaMatricula.add(txtMatricula);

        String[] modelosPeriodo= {"1º", "2º", "3º", "4º", "5º"};
        cbPeriodos = new JComboBox<>(modelosPeriodo);

        linhaMatricula.add(new JLabel("Período"));
        linhaMatricula.add(cbPeriodos);

        btnIniciar = new JButton("Iniciar");
        linhaMatricula.add(btnIniciar);


        painelMatricula.add(linhaNome);
        painelMatricula.add(linhaMatricula);

        add(painelMatricula, BorderLayout.NORTH);

        String[] itensTabela = {"Código", "Disciplina", "Pré-requisito", "Situação"};

        DefaultTableModel modeloMaterias;
        modeloMaterias = new DefaultTableModel(itensTabela,0);
        JTable tabelaMaterias = new JTable(modeloMaterias);

        JScrollPane painelMaterias = new JScrollPane(tabelaMaterias);

        painelMaterias.setVisible(false);

        add(painelMaterias, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        btnMatricular = new JButton("Matricular");
        painelBotoes.add(btnMatricular);

        btnCancelarMatricula = new JButton("Cancelar Matrícula");
        painelBotoes.add(btnCancelarMatricula);

        btnConcluir = new JButton("Concluir");
        painelBotoes.add(btnConcluir);


        add(painelBotoes, BorderLayout.SOUTH);

        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JDialog materiasFeitas = new JDialog();


            }
        });

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PainelRematricula().setVisible(true);
            }
        });
    }

}
