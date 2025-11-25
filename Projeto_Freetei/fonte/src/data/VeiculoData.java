package data;

import model.Veiculo;

public class VeiculoData implements Crud {
    @Override
    public boolean create() {
        return false;
    }

    public boolean create(Veiculo veiculo) {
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
