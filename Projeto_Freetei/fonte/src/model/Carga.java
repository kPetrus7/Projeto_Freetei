package model;

public class Carga {
    private int cod;
    private String descricao;
    private String observacoes;

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Carga() {

        cod = 0;
        descricao = new String();
        observacoes = new String();
    }

    public Carga(int cod, String descricao, String observacoes) {

        this.cod = 0;

        if (descricao.length() > 0) {
            this.descricao = descricao;
        } else {
            return;
        }
        if (observacoes.length() > 0) {
            this.observacoes = observacoes;
        } else {
            return;
        }
    }
}
