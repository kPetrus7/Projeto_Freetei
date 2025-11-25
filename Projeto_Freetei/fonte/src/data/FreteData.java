package data;

import model.Frete;

public class FreteData implements Crud{

    @Override
    public boolean create() {
        return false;
    }

    public boolean create(Frete frete) {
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
