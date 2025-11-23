
//Handler
public class Cheetos extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("Cheetos")) {
            vm.dispense("Cheetos");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}
