package org.example;

import model.Apple;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;
import model.Food;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100.0);
        Apple redApple = new Apple(10, 50.0, Colour.RED_APPLE);
        Apple greenApple = new Apple(8, 60.0, Colour.GREEN_APPLE);

        Food[] products = new Food[]{meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Сумма без скидки: " + cart.getTotalPriceWithoutDiscount());
        System.out.println("Сумма со скидкой: " + cart.getTotalPriceWithDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " + cart.getVegetarianTotalPrice());


    }
}
