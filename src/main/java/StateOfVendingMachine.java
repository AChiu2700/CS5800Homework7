
public interface StateOfVendingMachine {
    void selectSnack(VendingMachine vm, String snackName);
    void insertMoney(VendingMachine vm, double amount);
    void dispenseSnack(VendingMachine vm);
}
