package visao;

import Modelo.Aluno;
import Modelo.Materia;
import Serviços.Arquivos;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DialogoMatriculasFeitas extends JDialog {

    public DialogoMatriculasFeitas(JFrame dono, ArrayList<Aluno> alunos) {
        //true deixa o dialogo modal (trava a tela de tras)
        super(dono, "Matrículas feitas", true);
        setLayout(new BorderLayout(5, 5));

        //o aluno guarda so o codigo das materias, entao carrega todas pra achar o nome
        ArrayList<Materia> todas = new Arquivos().importarDoTxt();
        StringBuilder texto = new StringBuilder();

        if (alunos.isEmpty()) {
            texto.append("Nenhuma matrícula feita ainda.");
        }

        //monta o texto de cada aluno
        for (Aluno a : alunos) {
            texto.append("Aluno: ").append(a.getNome()).append("\n");
            texto.append("Matrícula: ").append(a.getMatricula()).append("\n");
            texto.append("Período: ").append(a.getPeriodo()).append("º\n");
            texto.append("Matérias:\n");

            //pra cada codigo matriculado, procura a materia e coloca "codigo - nome"
            for (String codigo : a.getMatriculadas()) {
                for (Materia m : todas) {
                    if (m.getCodigo().equals(codigo)) {
                        texto.append("   ").append(codigo).append(" - ").append(m.getNomeMateria()).append("\n");
                    }
                }
            }
            texto.append("\n");
        }

        //campo de texto so pra leitura, dentro de um scroll
        JTextArea area = new JTextArea(texto.toString());
        area.setEditable(false);
        area.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        add(new JScrollPane(area), BorderLayout.CENTER);

        //botao fechar
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        painelBotao.add(btnFechar);
        add(painelBotao, BorderLayout.SOUTH);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(dono);
    }
}