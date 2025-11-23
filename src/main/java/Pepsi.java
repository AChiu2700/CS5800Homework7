
//Handler

public class Pepsi extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("Pepsi")) {
            vm.dispense("Pepsi");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}
