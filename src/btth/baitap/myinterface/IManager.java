package btth.baitap.myinterface;

public interface IManager<T > {

    void add (T item);
    void delete (int item);
    void update(T item);
    void displayAll();
}
