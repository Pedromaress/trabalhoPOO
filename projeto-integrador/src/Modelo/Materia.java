package Modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Materia implements Serializable {

    public static final long serializacaoVersao = 1L;

    private String codigo;
    private String nomeMateria;
    private int periodo;
    private ArrayList<String> preRequisitos;


    public Materia(String codigo, String nomeMateria, int periodo, ArrayList<String> preRequisitos) {
        this.codigo = codigo;
        this.nomeMateria = nomeMateria;
        this.periodo = periodo;
        this.preRequisitos = preRequisitos;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNomeMateria() {
        return nomeMateria;
    }

    public int getPeriodo() {
        return periodo;
    }

    public ArrayList<String> getPreRequisitos() {
        return preRequisitos;
    }
}
