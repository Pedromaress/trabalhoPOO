package Serviços;

import Modelo.Materia;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import Modelo.Aluno;
public class Arquivos{

    public static final String PPC = "ppc.txt";
    public static final String DAT = "ppc.dat";
    public static final String MATRICULAS = "matriculas.dat";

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

    //serializacao após matricular. salva a matricula no .dat
    public void salvarMatricula(Aluno aluno){
        //le o que ja tem salvo, senao a gravacao apagava as matriculas anteriores
        ArrayList<Aluno> lista = lerMatriculas();

        //se ja existe uma matricula com esse numero, tira a antiga pra nao duplicar
        lista.removeIf(a -> a.getMatricula().equals(aluno.getMatricula()));
        lista.add(aluno);

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MATRICULAS))){
            //transforma a lista inteira em bytes e grava no arquivo
            oos.writeObject(lista);
        }catch (IOException e){
            JOptionPane.showMessageDialog(null, "Erro ao salvar a matrícula!!", "ERRO",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    //deserializacao: le o .dat e devolve a lista de alunos
    @SuppressWarnings("unchecked")
    public ArrayList<Aluno> lerMatriculas(){
        ArrayList<Aluno> lista = new ArrayList<>();
        File arquivo = new File(MATRICULAS);

        //se o arquivo ainda nao existe, devolve a lista vazia
        if(!arquivo.exists()){
            return lista;
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))){
            //volta os bytes pra lista de alunos (o cast é por causa do readObject devolver Object)
            lista = (ArrayList<Aluno>) ois.readObject();
        }catch (IOException | ClassNotFoundException e){
            JOptionPane.showMessageDialog(null, "Erro ao ler as matrículas!!", "ERRO",
                    JOptionPane.ERROR_MESSAGE);
        }

        return lista;
    }


}