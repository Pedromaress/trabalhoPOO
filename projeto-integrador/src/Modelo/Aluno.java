package Modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Aluno implements Serializable {
    private static final long serialVersionUID = 1L;

    private String matricula;
    private int periodo;
    private ArrayList<String> concluidas;
    private ArrayList<String> matriculadas;
    private String nome;


    public Aluno(String nome, String matricula, ArrayList<String> concluidas, ArrayList<String> matriculadas, int periodo) {
        this.nome = nome;
        this.matricula = matricula;
        this.concluidas = concluidas;
        this.matriculadas = matriculadas;
        this.periodo = periodo;
    }

    public String getNome() {return nome;}

    public int getPeriodo() {return periodo;}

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
