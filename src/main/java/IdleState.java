
public class IdleState implements StateOfVendingMachine {

     @Override
    public void selectSnack(VendingMachine vm, String snackName) {
        vm.setSelectedSnack(snackName);

        Snack s = vm.getSnack(snackName);
        if (s != null) {
            System.out.println();
            String price = String.format("$%.2f", s.getPrice());
            System.out.println("Snack selected: " + snackName + " (" + price + ")");
            System.out.println("Quantity: " + s.getQuantity());
        } else {
            System.out.println("Snack selected: " + snackName);
        }

        vm.setState(new WaitingForMoneyState());
    }

    @Override
    public void insertMoney(VendingMachine vm, double amount) {
        System.out.println("Please select a snack first.");
    }

    @Override
    public void dispenseSnack(VendingMachine vm) {
        System.out.println("No snack selected.");
    }
}
