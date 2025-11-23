public class DispensingState implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine vm, String snackName) {
        System.out.println("Currently dispensing. Please wait.");
    }

    @Override
    public void insertMoney(VendingMachine vm, double amount) {
        System.out.println("Already paid.");
    }

    @Override
    public void dispenseSnack(VendingMachine vm) {
        vm.startDispenseChain();
        vm.setState(new IdleState());
    }
}
