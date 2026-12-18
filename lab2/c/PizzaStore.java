public class PizzaStore {

    private PizzaFactory factory;

    public PizzaStore() {
        this.factory = new PizzaFactory();
    }

    public Pizza OrderPizza(String order) {
        return factory.getPizza(order);
    }

    public static void main(String[] args) {
        PizzaStore Maxwells = new PizzaStore();
        Pizza Order = Maxwells.OrderPizza("Cheese");
        Order.prepare();
        Order.bake();
        Order.cut();
        Order.box();
        Order = Maxwells.OrderPizza("greek");
        Order.prepare();
        Order.bake();
        Order.cut();
        Order.box();
        Order = Maxwells.OrderPizza("glutenfree");
        Order.prepare();
        Order.bake();
        Order.cut();
        Order.box();
        Order = Maxwells.OrderPizza("pepperoni");
        Order.prepare();
        Order.bake();
        Order.cut();
        Order.box();
    }
}