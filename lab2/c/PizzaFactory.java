public class PizzaFactory {

    public Pizza getPizza(String type) {
        if (type == null) {
            return null;
        }

        switch (type.toLowerCase()) {
            case "cheese":
                return new CheesePizza();
            case "greek":
                return new GreekPizza();
            case "pepperoni":
                return new PepperoniPizza();
            case "glutenfree":
                return new GlutenFreePizza();
            default:
                return null;
        }
    }
}
