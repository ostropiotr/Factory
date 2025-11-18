package edu.io;

public class TokenFactory {

    public static EmptyToken createEmptyToken() {
        return new EmptyToken();
    }

    public static GoldToken createGoldToken() {
        return new GoldToken(0);
    }

    public static FoodToken createFoodToken() {
        return new FoodToken(0);
    }

    public static ShovelToken createShovelToken() {
        return new ShovelToken(0);
    }

}
