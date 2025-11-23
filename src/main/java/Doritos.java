
//Handler

public class Doritos extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("Doritos")) {
            vm.dispense("Doritos");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}
