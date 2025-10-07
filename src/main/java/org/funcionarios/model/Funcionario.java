package org.funcionarios.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Funcionario {
    private String nome;
    private String cpf;
    private String cargo;
    private DoubleProperty salario = new SimpleDoubleProperty();
    private Endereco endereco;
    private String nascimento;
    private String contrato;

    public Funcionario(String nome, String cpf, String cargo, double salario, String nascimento, String contrato, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.salario.set(salario);
        this.nascimento = nascimento;
        this.contrato = contrato;
        this.endereco = endereco;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public double getSalario() { return salario.get(); }
    public void setSalario(double salario) { this.salario.set(salario); }
    public DoubleProperty salarioProperty() { return salario; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    public String getNascimento() { return nascimento; }
    public void setNascimento(String nascimento) { this.nascimento = nascimento; }

    public String getContrato() { return contrato; }
    public void setContrato(String contrato) { this.contrato = contrato; }

    @Override
    public String toString() {
        return nome + ";" + cpf + ";" + cargo + ";" + salario.get() + ";" + nascimento + ";" + contrato + ";" + endereco.toString();
    }
}
