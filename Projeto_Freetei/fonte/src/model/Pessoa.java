package model;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String cpf;
    private String cidade;
    private String estado;
    private boolean status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Pessoa() {
        id = 0;
        nome = new String();
        cpf = new String();
        cidade = new String();
        estado = new String();
        status = true;
    }

    public Pessoa(String nome, String cpf, String cidade, String estado) {

        this.id = 0
        ;

        if (nome != null) {
            this.nome = nome;
        } else {
            System.out.println("Nome deve ser válido");
            return;
        }
        
        if (cpf != null) {
            this.cpf = cpf;
        } else {
            System.out.println("CPF deve ser válido");
            return;
        }

        if (cidade != null) {
            this.cidade = cidade;
        } else {
            System.out.println("Cidade deve ser válido");
            return;
        }
        
        if (estado != null) {
            this.estado = estado;
        } else {
            System.out.println("Estado deve ser válido");
            return;
        }

        this.status = true;
    }

    public abstract void cadastrar();
}