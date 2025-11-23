import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VendingMachineTest {

    private VendingMachine vm;

    @BeforeEach
    void setup() {
        vm = new VendingMachine();

        vm.addSnack(new Snack("Coke", 1.80, 5));
        vm.addSnack(new Snack("Pepsi", 1.65, 5));
        vm.addSnack(new Snack("Cheetos", 1.40, 3));
        vm.addSnack(new Snack("Doritos", 1.95, 4));
        vm.addSnack(new Snack("KitKat", 1.20, 2));
        vm.addSnack(new Snack("Snickers", 1.50, 1));

        SnackDispenserHandler coke = new Coke();
        SnackDispenserHandler pepsi = new Pepsi();
        SnackDispenserHandler cheetos = new Cheetos();
        SnackDispenserHandler doritos = new Doritos();
        SnackDispenserHandler kitkat = new KitKat();
        SnackDispenserHandler snickers = new Snickers();

        coke.setNext(pepsi);
        pepsi.setNext(cheetos);
        cheetos.setNext(doritos);
        doritos.setNext(kitkat);
        kitkat.setNext(snickers);

        vm.setChain(coke);
    }

    @Test
    void testDispenseWorks() {
        vm.selectSnack("Coke");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        assertEquals(4, vm.getSnack("Coke").getQuantity());
    }

    @Test
    void testNotEnoughMoney() {
        vm.selectSnack("Doritos");
        vm.insertMoney(1.00);
        vm.dispenseSnack();

        assertEquals(4, vm.getSnack("Doritos").getQuantity());
    }

    @Test
    void testOutOfStock() {
        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        assertEquals(0, vm.getSnack("Snickers").getQuantity());
    }

    @Test
    void testChainReachesCorrectHandler() {
        vm.selectSnack("KitKat");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        assertEquals(1, vm.getSnack("KitKat").getQuantity());
    }
}
