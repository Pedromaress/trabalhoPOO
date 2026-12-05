package visao;

import Modelo.Materia;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DialogoMateriasFeitas extends JDialog {

    //guarda todos os checkboxes pra poder ver quais estão marcados depois
    private ArrayList<JCheckBox> caixas = new ArrayList<>();
    //codigos das materias marcadas, é o resultado do dialogo
    private ArrayList<String> concluidas = new ArrayList<>();

    public DialogoMateriasFeitas(JFrame dono, int periodo, ArrayList<Materia> materias) {
        //true no final deixa o dialogo modal (trava a tela de tras)
        super(dono, "Histórico - " + periodo + "º período", true);
        setLayout(new BorderLayout(5, 5));

        //painel da lista, BoxLayout Y empilha um item embaixo do outro tendeu mike dougras
        JPanel painelLista = new JPanel();
        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));
        painelLista.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        painelLista.add(new JLabel("Marque o que já foi cursado:"));

        //cria um checkbox pra cada materia do periodo(o quadradinho)
        for (Materia m : materias) {
            JCheckBox cb = new JCheckBox(m.getCodigo() + " - " + m.getNomeMateria());
            //guarda o codigo dentro do checkbox pra pegar depois
            cb.setActionCommand(m.getCodigo());
            caixas.add(cb);
            painelLista.add(cb);
        }

        //scroll caso tenha muita materia mas acho que nao vai precisar
        add(new JScrollPane(painelLista), BorderLayout.CENTER);

        //painel do botao, alinhado a direita
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnContinuar = new JButton("Continuar");
        painelBotao.add(btnContinuar);
        add(painelBotao, BorderLayout.SOUTH);

        btnContinuar.addActionListener(e -> {
            //passa por todos os checkboxes e salva o codigo dos marcados
            for (JCheckBox cb : caixas) {
                if (cb.isSelected()) {
                    concluidas.add(cb.getActionCommand());
                }
            }
            //fecha o dialogo

            dispose();

        });

        //fechar no X só fecha o dialogo, não o programa
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(350, 300);
        //centraliza em cima da janela principal
        setLocationRelativeTo(dono);
    }

    //o PainelRematricula usa isso pra pegar o resultado
    public ArrayList<String> getConcluidas() {
        return concluidas;
    }


}