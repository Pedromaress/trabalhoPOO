package Serviços;

import Modelo.Materia;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class Arquivos{

    public static final String PPC = "ppc.txt";
    public static final String DAT = "ppc.dat";

    public ArrayList<Materia> importarDoTxt(){

        ArrayList<Materia> listaMaterias = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(PPC))){
            String linha;
            while((linha = br.readLine()) != null){
                if(linha.isBlank()){
                    continue;
                }

                //separa as linhas do arquivo, com ";"
                String[] c = linha.split(";");

                //cria o array pre-requisitos, para usar no ultimo argumento do construtor
                ArrayList<String> preRequisitos = new ArrayList<>();
                String campo = c[3].trim();

                //verifica se existe pre-requisito, se houver, separa os elementos por "," e adiciona ao array
                if(!campo.equals("0") && !campo.isEmpty()){
                    for(String p : campo.split(",")){
                        preRequisitos.add(p.trim());
                    }
                }


                listaMaterias.add(new Materia
                        (c[0].trim(), //codigo
                        c[1].trim(), //nome materia
                        Integer.parseInt(c[2].trim()), //periodo
                        preRequisitos)); //pre-requisitos
            }

        }catch (IOException e){
            JOptionPane.showMessageDialog(null, "Erro ao ler o arquivo!!", "ERRO",
                    JOptionPane.ERROR_MESSAGE);
        }

        return listaMaterias;
    }

    public void ParaDat(){
        ArrayList<Materia> lista = importarDoTxt();

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DAT))){
            oos.writeObject(lista);
        }catch (IOException e){
            JOptionPane.showMessageDialog(null, "Erro ao ler o arquivo!!", "ERRO",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


}