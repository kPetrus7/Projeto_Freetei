package data;

public interface Crud {

    public boolean create();
    public boolean read(int pk);
    public boolean update(int pk);
    public boolean delete(int pk);

}