package Modelo;

import java.util.ArrayList;

public class Aluno extends Pessoa{

    private String matricula;
    private int periodo;
    private ArrayList<String> concluidas;
    private ArrayList<String> matriculadas;


    public Aluno(String nome, String matricula, ArrayList<String> concluidas, ArrayList<String> matriculadas, int periodo) {
        super(nome);
        this.matricula = matricula;
        this.concluidas = concluidas;
        this.matriculadas = matriculadas;
        this.periodo = periodo;
    }

    public String getMatricula() {
        return matricula;
    }

    public ArrayList<String> getConcluidas() {
        return concluidas;
    }

    public ArrayList<String> getMatriculadas() {
        return matriculadas;
    }


}
