package model;

public class Frete {

    private int num;
    private int cotratante;
    private int motorista;
    private int veiculo;
    private int tipo_carga;
    private String origem;
    private String c_origem;
    private String destino;
    private String c_destino;
    private double valor;
    private String status;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getcotratante() {
        return cotratante;
    }

    public void setcotratante(int cotratante) {
        this.cotratante = cotratante;
    }

    public int getmotorista() {
        return motorista;
    }

    public void setmotorista(int motorista) {
        this.motorista = motorista;
    }

    public int getveiculo() {
        return veiculo;
    }

    public void setveiculo(int veiculo) {
        this.veiculo = veiculo;
    }

    public int getTipo_carga() {
        return tipo_carga;
    }

    public void setTipo_carga(int tipo_carga) {
        this.tipo_carga = tipo_carga;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getc_origem() {
        return c_origem;
    }

    public void setc_origem(String c_origem) {
        this.c_origem = c_origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getc_destino() {
        return c_destino;
    }

    public void setc_destino(String c_destino) {
        this.c_destino = c_destino;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Frete() {

        num = 0;
        cotratante = 0;
        motorista = 0;
        veiculo = 0;
        tipo_carga = 0;
        origem = new String();
        c_origem = new String();
        destino = new String();
        c_destino = new String();
        valor = 0.0;
        status = new String();

    }

    public Frete(int contratante, int motorista, int veiculo, int tipo_carga, String origem, String c_origem,
            String destino, String c_destino, double valor, String status) {

        this.num = 0;

        if (contratante >= 0) {
            this.cotratante = contratante;
        } else {
            return;
        }

        if (motorista >= 0) {
            this.motorista = motorista;
        } else {
            return;
        }

        if (veiculo >= 0) {
            this.veiculo = veiculo;
        } else {
            return;
        }

        if (tipo_carga >= 0) {
            this.tipo_carga = tipo_carga;
        } else {
            return;
        }

        if (origem.length() > 0) {
            this.origem = origem;
        } else {
            return;
        }

        if (c_origem != null) {
            this.c_origem = c_origem;
        } else {
            return;
        }

        if (destino.length() > 0) {
            this.destino = destino;
        } else {
            return;
        }

        if (c_destino != null) {
            this.c_destino = c_destino;
        } else {
            return;
        }

        if(valor >= 0.0) {
            this.valor = valor;
        } else {
            return;
        }

        if (status != null) {
            this.status = status;
        } else {
            return;
        }
    }

}
