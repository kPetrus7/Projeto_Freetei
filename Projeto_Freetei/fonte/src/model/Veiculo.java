package model;

public class Veiculo {

    private int cod;
    private String chassi;
    private String placa;
    private String cor;

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Veiculo() {

        cod = 0;
        chassi = new String();
        placa = new String();
        cor = new String();
    }

    public Veiculo(int cod, String chassi, String placa, String cor) {

        this.cod = 0;

        if (chassi.length() > 0) {
            this.chassi = chassi;
        } else {
            return;
        }
        if (placa.length() > 0) {
            this.placa = placa;
        } else {
            return;
        }
        if (cor.length() > 0) {
            this.cor = cor;
        } else {
            return;
        }
    }

    public Manutencao gerarManutenção(int veiculo_cod, String descricao, String data_inicio, String data_limite, String km_inicio, String km_fim) {
        Manutencao manutencao = new Manutencao();
        return manutencao;
    }

}
