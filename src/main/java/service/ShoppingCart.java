package service;
import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount() {
        double sum = 0.0;
        for (Food item : items) {
            sum += item.getAmount() * item.getPrice();
        }
        return sum;
    }

    public double getTotalPriceWithDiscount() {
        double sum = 0.0;
        for (Food item : items) {
            double discount = item.getDiscount(); // 0 по умолчанию, 60 для красных яблок
            double itemPrice = item.getAmount() * item.getPrice();
            sum += itemPrice * (1 - discount / 100.0);
        }
        return sum;
    }

    public double getVegetarianTotalPrice() {
        double sum = 0.0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                sum += item.getAmount() * item.getPrice();
            }
        }
        return sum;
    }
}