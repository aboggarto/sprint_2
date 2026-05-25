package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {
    String colour;
    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }
    @Override
    public double getDiscount() {
        if (Colour.RED_APPLE.equalsIgnoreCase(colour)) {
            return Discount.RED_APPLE_DISCOUNT;
        }
        if (Colour.GREEN_APPLE.equalsIgnoreCase(colour)) {
            return Discount.GREEN_APPLE_DISCOUNT; //добавила использование GREEN_APPLE_DISCOUNT
        }
        return 0.0;
    }

}
