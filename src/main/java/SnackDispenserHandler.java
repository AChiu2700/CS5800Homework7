
public abstract class SnackDispenserHandler {
    protected SnackDispenserHandler next;

    public void setNext(SnackDispenserHandler next) {
        this.next = next;
    }

    public abstract void handle(VendingMachine vm, String snackName);
}
