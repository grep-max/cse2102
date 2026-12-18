import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PizzaFactoryTests {

    private PizzaFactory factory;
    private PrintStream originalOut;
    private ByteArrayOutputStream captured;

    @Before
    public void setUp() {
        factory = new PizzaFactory();
        originalOut = System.out;
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
    }

    // Runs the full lifecycle knowing only the Pizza base type (Liskov client).
    private static void makePizza(Pizza pizza) {
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
    }

    private String[] outputLines() {
        String out = captured.toString().trim();
        return out.isEmpty() ? new String[0] : out.split("\\R");
    }

    private void assertLifecycle(String name) {
        String[] lines = outputLines();
        assertEquals(4, lines.length);
        assertEquals("Preparing " + name, lines[0]);
        assertEquals("Baking " + name, lines[1]);
        assertEquals("Cutting " + name, lines[2]);
        assertEquals("Boxing " + name, lines[3]);
    }

    // ---- Factory: each type ----

    @Test
    public void factoryReturnsCheesePizza() {
        Pizza pizza = factory.getPizza("cheese");

        assertNotNull(pizza);
        assertTrue(pizza instanceof CheesePizza);
    }

    @Test
    public void factoryReturnsGreekPizza() {
        Pizza pizza = factory.getPizza("greek");

        assertNotNull(pizza);
        assertTrue(pizza instanceof GreekPizza);
    }

    @Test
    public void factoryReturnsPepperoniPizza() {
        Pizza pizza = factory.getPizza("pepperoni");

        assertNotNull(pizza);
        assertTrue(pizza instanceof PepperoniPizza);
    }

    @Test
    public void factoryReturnsGlutenFreePizza() {
        Pizza pizza = factory.getPizza("glutenfree");

        assertNotNull(pizza);
        assertTrue(pizza instanceof GlutenFreePizza);
    }

    // ---- Factory: edge cases ----

    @Test
    public void factoryIsCaseInsensitive() {
        assertTrue(factory.getPizza("CHEESE") instanceof CheesePizza);
        assertTrue(factory.getPizza("Greek") instanceof GreekPizza);
        assertTrue(factory.getPizza("PePpErOnI") instanceof PepperoniPizza);
        assertTrue(factory.getPizza("GlutenFree") instanceof GlutenFreePizza);
    }

    @Test
    public void factoryReturnsNullForUnknownType() {
        assertNull(factory.getPizza("mystery"));
    }

    @Test
    public void factoryReturnsNullForNullType() {
        assertNull(factory.getPizza(null));
    }

    @Test
    public void factoryReturnsNullForEmptyType() {
        assertNull(factory.getPizza(""));
    }

    @Test
    public void factoryDoesNotTrimWhitespaceOrAcceptAlternateSpellings() {
        assertNull(factory.getPizza(" cheese "));
        assertNull(factory.getPizza("gluten-free"));
        assertNull(factory.getPizza("gluten free"));
        assertNull(factory.getPizza("peperoni"));
    }

    @Test
    public void factoryReturnsNewInstanceEachCall() {
        Pizza first = factory.getPizza("cheese");
        Pizza second = factory.getPizza("cheese");

        assertNotSame(first, second);
    }

    // ---- PizzaStore ----

    @Test
    public void pizzaStoreOrdersPizzaThroughFactory() {
        PizzaStore store = new PizzaStore();
        Pizza pizza = store.OrderPizza("cheese");

        assertNotNull(pizza);
        assertTrue(pizza instanceof CheesePizza);
    }

    @Test
    public void pizzaStoreOrdersEveryType() {
        PizzaStore store = new PizzaStore();

        assertTrue(store.OrderPizza("cheese") instanceof CheesePizza);
        assertTrue(store.OrderPizza("greek") instanceof GreekPizza);
        assertTrue(store.OrderPizza("pepperoni") instanceof PepperoniPizza);
        assertTrue(store.OrderPizza("glutenfree") instanceof GlutenFreePizza);
    }

    @Test
    public void pizzaStoreReturnsNullForUnknownOrNullOrder() {
        PizzaStore store = new PizzaStore();

        assertNull(store.OrderPizza("pineapple"));
        assertNull(store.OrderPizza(null));
    }

    @Test
    public void pizzaStoreMainRunsFullScenario() {
        PizzaStore.main(new String[0]);

        String[] lines = outputLines();
        assertEquals(16, lines.length);
        assertEquals("Preparing Cheese Pizza", lines[0]);
        assertEquals("Boxing Pepperoni Pizza", lines[15]);
    }

    // ---- Lifecycle: prepare -> bake -> cut -> box ----

    @Test
    public void cheesePizzaLifecycle() {
        makePizza(factory.getPizza("cheese"));
        assertLifecycle("Cheese Pizza");
    }

    @Test
    public void greekPizzaLifecycle() {
        makePizza(factory.getPizza("greek"));
        assertLifecycle("Greek Pizza");
    }

    @Test
    public void pepperoniPizzaLifecycle() {
        makePizza(factory.getPizza("pepperoni"));
        assertLifecycle("Pepperoni Pizza");
    }

    @Test
    public void glutenFreePizzaLifecycle() {
        makePizza(factory.getPizza("glutenfree"));
        assertLifecycle("Gluten-Free Pizza");
    }

    @Test
    public void basePizzaLifecycle() {
        makePizza(new Pizza());
        assertLifecycle("Pizza");
    }

    // ---- Liskov substitution ----

    @Test
    public void liskovPrinciplePizzaSubstitution() {
        Pizza cheese = factory.getPizza("cheese");
        Pizza greek = factory.getPizza("greek");
        Pizza glutenFree = factory.getPizza("glutenfree");
        Pizza pepperoni = factory.getPizza("pepperoni");

        assertNotNull(cheese);
        assertNotNull(greek);
        assertNotNull(glutenFree);
        assertNotNull(pepperoni);

        cheese.prepare();
        greek.bake();
        glutenFree.cut();
        pepperoni.box();

        assertTrue(cheese instanceof Pizza);
        assertTrue(greek instanceof Pizza);
        assertTrue(glutenFree instanceof Pizza);
        assertTrue(pepperoni instanceof Pizza);
    }

    @Test
    public void liskovEverySubtypeHonorsBaseContract() {
        // The same client code (makePizza) works for the base type and every
        // subtype, and each one produces exactly one step per lifecycle method
        // in the same order the base Pizza does.
        Pizza[] pizzas = {
            new Pizza(),
            factory.getPizza("cheese"),
            factory.getPizza("greek"),
            factory.getPizza("pepperoni"),
            factory.getPizza("glutenfree"),
        };
        String[] steps = {"Preparing ", "Baking ", "Cutting ", "Boxing "};

        for (Pizza pizza : pizzas) {
            captured.reset();
            makePizza(pizza);

            String[] lines = outputLines();
            assertEquals(steps.length, lines.length);
            for (int i = 0; i < steps.length; i++) {
                assertTrue(lines[i].startsWith(steps[i]));
                assertTrue(lines[i].endsWith("Pizza"));
            }
        }
    }
}
