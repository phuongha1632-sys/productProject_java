package controller;
import java.util.List;

public interface IManagement<T> {
    void createNewList(List<T> newItems);
    void addItem(T item);
    boolean updateItem(T item);
    boolean removeById(String id);
    T findById(String id);
    void printAll();
    
    void saveToBinaryFile(String filePath);
    List<T> loadFromBinaryFile(String filePath);
    void saveToTextFile(String filePath);
    List<T> loadFromTextFile(String filePath);
}