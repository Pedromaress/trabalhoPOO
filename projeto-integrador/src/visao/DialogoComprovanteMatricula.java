package visao;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DialogoComprovanteMatricula extends JDialog {

    public DialogoComprovanteMatricula(JFrame dono, String nome, String matricula,
                              int periodo, ArrayList<String> linhasMaterias) {
        super(dono, "Comprovante de matrícula", true);
        setLayout(new BorderLayout(5, 5));

        //cabecalho com os dados do aluno
        JPanel painelDados = new JPanel(new GridLayout(3, 1));
        painelDados.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        painelDados.add(new JLabel("Aluno: " + nome));
        painelDados.add(new JLabel("Matrícula: " + matricula));
        painelDados.add(new JLabel("Período: " + periodo + "º"));
        add(painelDados, BorderLayout.NORTH);

        //lista das materias matriculadas
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (String linha : linhasMaterias) {
            modeloLista.addElement(linha);
        }
        JList<String> lista = new JList<>(modeloLista);
        JScrollPane scroll = new JScrollPane(lista);

        //cria uma moldura ao redor do scroll e um titulo
        scroll.setBorder(BorderFactory.createTitledBorder("Matérias matriculadas"));
        add(scroll, BorderLayout.CENTER);

        //botao fechar
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnFechar = new JButton("Fechar");
        //fecha o dialogo ao clicar no botão
        btnFechar.addActionListener(e -> dispose());
        painelBotao.add(btnFechar);
        add(painelBotao, BorderLayout.SOUTH);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(420, 350);
        setLocationRelativeTo(dono);
    }
}