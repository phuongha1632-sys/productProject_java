package models;
public interface IAction {
    String displayInfo();
    double applyDiscount(double percent);
    double calculateTotalPrice();
}
    