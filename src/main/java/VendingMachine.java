
import java.util.HashMap;

public class VendingMachine {
    private StateOfVendingMachine state;
    private HashMap<String, Snack> snacks;
    private String selectedSnack = "";
    private double moneyInserted = 0.0;

    private SnackDispenserHandler chain;

    public VendingMachine() {
        state = new IdleState();
        snacks = new HashMap<>();
    }

    public void addSnack(Snack s) {
        snacks.put(s.getName(), s);
    }

    public void setSelectedSnack(String name) {
        selectedSnack = name;
    }

    public Snack getSnack(String name) {
        return snacks.get(name);
    }

    public void addMoney(double amount) {
        moneyInserted += amount;
    }

    public void setState(StateOfVendingMachine newState) {
        state = newState;
    }

    public void selectSnack(String name) {
        state.selectSnack(this, name);
    }

    public void insertMoney(double amount) {
        state.insertMoney(this, amount);
    }

    public void dispenseSnack() {
        state.dispenseSnack(this);
    }

    public void startDispenseChain() {
        chain.handle(this, selectedSnack);
        moneyInserted = 0; 
    }

    public void setChain(SnackDispenserHandler chain) {
        this.chain = chain;
    }

    public void dispense(String name) {
        Snack s = snacks.get(name);

        if (s == null) {
            System.out.println("Snack not found.");
            return;
        }

        if (s.getQuantity() <= 0) {
            System.out.println(name + " is OUT OF STOCK!");
            return;
        }

        if (moneyInserted < s.getPrice()) {
            System.out.println("Not enough money. Returning: " 
            + String.format("$%.2f", moneyInserted));
            return;
        }

        s.reduceQuantity();
        System.out.println("Dispensing: " + name);
        System.out.println("Change: " 
        + String.format("$%.2f", moneyInserted - s.getPrice()));

    }
}
