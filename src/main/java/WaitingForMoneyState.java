
public class WaitingForMoneyState implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine vm, String snackName) {
        System.out.println("Snack already selected.");
    }

    @Override
    public void insertMoney(VendingMachine vm, double amount) {
        vm.addMoney(amount);
        System.out.println("Money inserted: " 
        + String.format("$%.2f", amount));
        vm.setState(new DispensingState());
    }

    @Override
    public void dispenseSnack(VendingMachine vm) {
        System.out.println("Please insert money first.");
    }
}
