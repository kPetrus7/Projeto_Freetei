package data;

import model.Carga;

public class CargaData implements Crud {
    @Override
    public boolean create() {
        return false;
    }

    public boolean create(Carga carga) {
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
