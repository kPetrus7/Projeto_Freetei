package model;

public class Manutencao {
    
    private int num;
    private int veiculo_cod;
    private String descricao;
    private String data_inicio;
    private String data_limite;
    private String km_inicio;
    private String km_fim;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getVeiculo_cod() {
        return veiculo_cod;
    }
    public void setVeiculo_cod(int veiculo_cod) {
        this.veiculo_cod = veiculo_cod;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getData_inicio() {
        return data_inicio;
    }
    public void setData_inicio(String data_inicio) {
        this.data_inicio = data_inicio;
    }
    public String getData_limite() {
        return data_limite;
    }
    public void setData_limite(String data_limite) {
        this.data_limite = data_limite;
    }
    public String getKm_inicio() {
        return km_inicio;
    }
    public void setKm_inicio(String km_inicio) {
        this.km_inicio = km_inicio;
    }
    public String getKm_fim() {
        return km_fim;
    }
    public void setKm_fim(String km_fim) {
        this.km_fim = km_fim;
    }  

    public Manutencao() {

        this.num = 0;
        this.veiculo_cod = 0;
        this.descricao = new String();
        this.data_inicio = new String();
        this.data_limite = new String();
        this.km_inicio = new String();
        this.km_fim = new String();
    }
    
    public Manutencao(int veiculo_cod, String descricao, String data_inicio, String data_limite, String km_inicio, String km_fim) {

        this.num = 0;

        if (veiculo_cod >= 0) {
            this.veiculo_cod = veiculo_cod;
        } else {
            return;
        }
        if (descricao.length() > 0) {
            this.descricao = descricao;
        } else {
            return;
        }
        if (data_inicio.length() > 0) {
            this.data_inicio = data_inicio;
        } else {
            return;
        }
        if (data_limite.length() > 0) {
            this.data_limite = data_limite;
        } else {
            return;
        }
        if (km_inicio.length() > 0) {
            this.km_inicio = km_inicio;
        } else {
            return;
        }
        if (km_fim.length() > 0) {
            this.km_fim = km_fim;
        } else {
            return;
        }
    }

}
