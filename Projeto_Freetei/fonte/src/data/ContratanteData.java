package data;

import model.Pessoa;

public class ContratanteData implements Crud {
    @Override
    public boolean create() {
        return false;
    }

    public boolean create(Pessoa pessoa) {
        return false;
    }

    @Override
    public boolean read(int pk) {
        return false;
    }

    @Override
    public boolean update(int pk) {
        return false;
    }

    @Override
    public boolean delete(int pk) {
        return false;
    }

}
