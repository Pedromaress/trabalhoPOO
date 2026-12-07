package visao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Modelo.Aluno;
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
    private JTable tabelaMaterias;
    private JButton btnVerMatriculas;

    //atributos do dialogoMateriasFeitas
    private DefaultTableModel modeloMaterias;
    private JScrollPane painelMaterias;


    //array pras materias concluidas
    private ArrayList<String> concluidas = new ArrayList<>();
    private ArrayList<String> matriculadas = new ArrayList<>();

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

        modeloMaterias = new DefaultTableModel(itensTabela,0);
        tabelaMaterias = new JTable(modeloMaterias);

        painelMaterias = new JScrollPane(tabelaMaterias);

        painelMaterias.setVisible(false);

        add(painelMaterias, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        //botao que abre a tela com todos os alunos matriculados
        btnVerMatriculas = new JButton("Ver matrículas");
        painelBotoes.add(btnVerMatriculas);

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

        //muda a situação do painel para matriculado
        btnMatricular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] linhas= tabelaMaterias.getSelectedRows();

                for(int linha : linhas){
                    //lê o código da linha (coluna 0).
                    String codigo = (String) modeloMaterias.getValueAt(linha, 0);

                    //confere se matriculados possui o codigo da linha, se nao possui, adiciona
                    if(!matriculadas.contains(codigo)){
                        matriculadas.add(codigo);
                        //acessa a coluna 3 da linha e coloca "matriculado"
                        modeloMaterias.setValueAt("Matriculado", linha, 3);
                    }
                }
            }
        });

        btnCancelarMatricula.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] linhas= tabelaMaterias.getSelectedRows();

                for(int linha : linhas){
                    //lê o código da linha (coluna 0).
                    String codigo = (String) modeloMaterias.getValueAt(linha, 0);

                    //confere se matriculados possui o codigo da linha, se possui, remove
                    if(matriculadas.contains(codigo)){
                        matriculadas.remove(codigo);
                        //acessa a coluna 3 da linha e coloca "disponivel"
                        modeloMaterias.setValueAt("Disponível", linha, 3);
                    }
                }
            }
        });
        //le o .dat (deserializacao) e abre o dialogo com os alunos
        btnVerMatriculas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //PainelRematricula.this porque aqui dentro o this seria o ActionListener
                new DialogoMatriculasFeitas(PainelRematricula.this, new Arquivos().lerMatriculas()).setVisible(true);
            }
        });

        btnConcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText().trim();
                String matricula = txtMatricula.getText().trim();

                if(matriculadas.isEmpty()){
                    JOptionPane.showMessageDialog(painelMatricula,"Nenhuma matéria matriculada", "AVISO",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                concluir();

            }
        });

    }
    private void iniciar() {

        if(txtNome.getText().isEmpty() || txtMatricula.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "OS CAMPOS NOME E MATRÍCULA NÃO PODEM ESTAR VAZIOS",
                    "AVISO", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ao clicar em iniciar, limpa o vetor de concluidas e matriculadas, para caso for cadastrar outro periodo
        concluidas.clear();
        matriculadas.clear();

        //pega o periodo escolhido no combo (index 0 = 1º periodo, por isso o +1)
        int periodo = cbPeriodos.getSelectedIndex() + 1;

        //no 1º periodo nao tem periodo anterior, entao nao abre o dialogo
        if (periodo > 1) {
            //lista so com as materias do periodo anterior ao escolhido
            ArrayList<Materia> anteriores = new ArrayList<>();
            for (Materia m : new Arquivos().importarDoTxt()) {

                //coloca como concluidas, todas as matérias dos períodos anteriores
                if (m.getPeriodo() < periodo - 1) {
                    concluidas.add(m.getCodigo());
                }

                if (m.getPeriodo() == periodo - 1) {
                    anteriores.add(m);
                }
            }

            //abre o dialogo e so continua quando ele for fechado (modal)
            DialogoMateriasFeitas dialogo = new DialogoMateriasFeitas(this, periodo - 1, anteriores);
            dialogo.setVisible(true);

            //guarda os codigos das materias que o aluno marcou como concluidas
            concluidas.addAll(dialogo.getConcluidas());
        }

        atualizarTabela();

        //após fechar o diálogo, o painel que estava oculto, passa a aparecer na tela
        painelMaterias.setVisible(true);
        revalidate();
        repaint();
    }

    //analisa o período selecionado e devolve a lista de matérias desse período
    private ArrayList<Materia> materiasDoPeriodo() {

        // pega o indice da box, para fazer referencia ao periodo
        int periodo = cbPeriodos.getSelectedIndex() + 1;
        ArrayList<Materia> lista = new ArrayList<>();

        //pega apenas as materias do periodo selecionado
        for (Materia m : new Arquivos().importarDoTxt()){
            if(m.getPeriodo() == periodo){
                lista.add(m);
            }
        }
        return lista;
    }

    private void atualizarTabela(){
        ArrayList<Materia> tabelaAtualizada = materiasDoPeriodo();

        //zera as linhas da tabela antes de preencher
        modeloMaterias.setRowCount(0);

        for(Materia m : tabelaAtualizada){
            if(estaDisponivel(m)) {
                modeloMaterias.addRow(new Object[]{m.getCodigo(), m.getNomeMateria(), textoPreRequisito(m), "Disponível"});
            }
        }

    }

    //meotod criado para controlar quais materias aparecerão na tabela em atualizarTabela()
    private boolean estaDisponivel(Materia m){

        //percorre os pre-requisitos da materia em questão, se estiverem dentro de concluídas, retorna true
        for(String cod : m.getPreRequisitos()){
            if(!concluidas.contains(cod)){
                return false;
            }
        }
        return true;
    }

    private String textoPreRequisito(Materia m){

        if(m.getPreRequisitos().isEmpty()){
            return "-";
        }

        return String.join(", ",m.getPreRequisitos());
    }

    private void concluir() {

        //valida se tem materia matriculada
        if (matriculadas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Matricule pelo menos uma matéria.");
            return;
        }

        //monta as linhas do comprovante
        ArrayList<String> linhas = new ArrayList<>();
        for (Materia m : materiasDoPeriodo()) {
            if (matriculadas.contains(m.getCodigo())) {
                linhas.add(m.getCodigo() + " - " + m.getNomeMateria());
            }
        }

        int periodo = cbPeriodos.getSelectedIndex() + 1;


        //DESSERIALIZACAO
        //monta o aluno com os dados da tela e salva no .dat
        //new ArrayList<>(...) salva uma copia, porque o iniciar() da clear nas listas originais
        Aluno aluno = new Aluno(txtNome.getText().trim(), txtMatricula.getText().trim(),
                new ArrayList<>(concluidas), new ArrayList<>(matriculadas), periodo);
        new Arquivos().salvarMatricula(aluno);

        //abre o comprovante
        new DialogoComprovanteMatricula(this, txtNome.getText(), txtMatricula.getText(),
                periodo, linhas).setVisible(true);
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
