package br.feevale.ameacasambientais;

import java.io.Serializable;

public class Ameaca implements Serializable {
    private int id;
    private String endereco;
    private String data;
    private String descricao;

    public Ameaca() {}

    public Ameaca(int id, String endereco, String data, String descricao) {
        this.id = id;
        this.endereco = endereco;
        this.data = data;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao + "\n" + data;
    }
}
