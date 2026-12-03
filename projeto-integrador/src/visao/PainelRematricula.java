package visao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Modelo.Materia;
import Serviços.Arquivos;
//importando a tela de matereas feitas
import java.util.ArrayList;

public class PainelRematricula extends JFrame {

    private JTextField txtNome;
    private JTextField txtMatricula;
    private JComboBox<String> cbPeriodos;
    private JButton btnIniciar;
    private JButton btnMatricular;
    private JButton btnCancelarMatricula;
    private JButton btnConcluir;
    //atributos do dialogoMateriasFeitas
    private DefaultTableModel modeloMaterias;
    private JScrollPane painelMaterias;

    //array pras materias concluidas
    private ArrayList<String> concluidas = new ArrayList<>();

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

                //nao sei bem oq é entao deixei comentado momentaneamente ok mike
                //JDialog materiasFeitas = new JDialog();

                iniciar();
            }
        });

    }
    private void iniciar() {
        //pega o periodo escolhido no combo (index 0 = 1º periodo, por isso o +1)
        int periodo = cbPeriodos.getSelectedIndex() + 1;

        //no 1º periodo nao tem periodo anterior, entao nao abre o dialogo
        if (periodo > 1) {
            //lista so com as materias do periodo anterior ao escolhido
            ArrayList<Materia> anteriores = new ArrayList<>();
            for (Materia m : new Arquivos().importarDoTxt()) {
                if (m.getPeriodo() == periodo - 1) {
                    anteriores.add(m);
                }
            }

            //abre o dialogo e so continua quando ele for fechado (modal)
            DialogoMateriasFeitas dialogo = new DialogoMateriasFeitas(this, periodo - 1, anteriores);
            dialogo.setVisible(true);
            //guarda os codigos das materias que o aluno marcou
            concluidas = dialogo.getConcluidas();
        }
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
