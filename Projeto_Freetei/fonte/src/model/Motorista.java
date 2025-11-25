package model;

public final class Motorista extends Pessoa {

    private String nCNH;
    private String tipoCNH;

    public String getnCNH() {
        return nCNH;
    }
    public void setnCNH(String nCNH) {
        this.nCNH = nCNH;
    }
    public String getTipoCNH() {
        return tipoCNH;
    }
    public void setTipoCNH(String tipoCNH) {
        this.tipoCNH = tipoCNH;
    }

    public Motorista() {

        super();
        this.nCNH = new String();
        this.tipoCNH = new String();
    }

    public Motorista(String nome, String cpf, String cidade, String estado, String nCNH, String tipoCNH) {
        
        super(nome, cpf, cidade, estado);
        this.nCNH = nCNH;
        this.tipoCNH = tipoCNH;
    }

    // Método cadastrar -- implementado na superclasse
    public void cadastrar() {

    }

    //Método Incluir Frete
    public Frete incluirFrete(int contratante, int motorista, int veiculo, int tipo_carga, String origem, String c_origem,
            String destino, String c_destino, double valor, String status) {

        Frete frete = new Frete(contratante, motorista, veiculo, tipo_carga, origem, c_origem,
            destino, c_destino, valor, status);
        return frete;
    } 

    //Método Finalinzar Frete
    public void finalizarFrete(Frete frete) {
        
    }

    //Método Incluir Contratante
    public Contratante incluirContratante(String nome, String cpf, String cidade, String estado) {

        Contratante contratante = new Contratante(nome, cpf, cidade, estado);
        return contratante;
    }

}   
