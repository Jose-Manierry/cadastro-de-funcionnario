package org.funcionarios.model;

public class Endereco {
    private String bairro;
    private String cidade;

    public Endereco(String bairro, String cidade) {
        this.bairro = bairro;
        this.cidade = cidade;
    }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    @Override
    public String toString() {
        return bairro + ";" + cidade;
    }
}

