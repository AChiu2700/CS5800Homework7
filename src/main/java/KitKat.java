
//Handler
public class KitKat extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("KitKat")) {
            vm.dispense("KitKat");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}
