
//Handler
public class Snickers extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("Snickers")) {
            vm.dispense("Snickers");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}
