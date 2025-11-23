
//Handler

public class Coke extends SnackDispenserHandler {
    @Override
    public void handle(VendingMachine vm, String snackName) {
        if (snackName.equalsIgnoreCase("Coke")) {
            vm.dispense("Coke");
        } else if (next != null) {
            next.handle(vm, snackName);
        }
    }
}