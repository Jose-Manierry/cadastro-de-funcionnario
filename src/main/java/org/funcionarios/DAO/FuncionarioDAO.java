package org.funcionarios.DAO;


import org.funcionarios.model.Funcionario;
import org.funcionarios.model.Endereco;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    private final String arquivo = "funcionarios.csv";

    public void salvar(Funcionario f) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, true))) {
            bw.write(f.toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                if (dados.length < 8) continue; // ignora linhas incompletas

                Endereco endereco = new Endereco(dados[6], dados[7]);
                Funcionario f = new Funcionario(
                        dados[0],               // nome
                        dados[1],               // cpf
                        dados[2],               // cargo
                        Double.parseDouble(dados[3]), // salario
                        dados[4],               // nascimento
                        dados[5],               // contrato
                        endereco
                );
                lista.add(f);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void atualizar(Funcionario f) {
        List<Funcionario> lista = listar();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCpf().equals(f.getCpf())) {
                lista.set(i, f);
                break;
            }
        }
        salvarTodos(lista);
    }

    public void excluir(Funcionario f) {
        List<Funcionario> lista = listar();
        lista.removeIf(func -> func.getCpf().equals(f.getCpf()));
        salvarTodos(lista);
    }

    private void salvarTodos(List<Funcionario> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {
            for (Funcionario f : lista) {
                bw.write(f.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
