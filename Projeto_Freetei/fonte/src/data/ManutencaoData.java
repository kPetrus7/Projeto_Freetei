package data;

import model.Manutencao;

public class ManutencaoData implements Crud {
    @Override
    public boolean create() {
        return false;
    }

    public boolean create(Manutencao manutencao) {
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
