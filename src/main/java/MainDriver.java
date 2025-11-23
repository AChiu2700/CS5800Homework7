public class MainDriver {
    public static void main(String[] args) {

        VendingMachine vm = new VendingMachine();

        // Adds snacks
        vm.addSnack(new Snack("Coke", 1.80, 5));
        vm.addSnack(new Snack("Pepsi", 1.65, 5));
        vm.addSnack(new Snack("Cheetos", 1.40, 3));
        vm.addSnack(new Snack("Doritos", 1.95, 4));
        vm.addSnack(new Snack("KitKat", 1.20, 2));
        vm.addSnack(new Snack("Snickers", 1.50, 1)); 
        
        // Chain: Coke -> Pepsi -> Cheetos -> Doritos -> KitKat -> Snickers
        SnackDispenserHandler coke = new Coke();
        SnackDispenserHandler pepsi = new Pepsi();
        SnackDispenserHandler cheetos = new Cheetos();
        SnackDispenserHandler doritos = new Doritos();
        SnackDispenserHandler kitkat = new KitKat();
        SnackDispenserHandler snickers = new Snickers();

        vm.setChain(coke);
        coke.setNext(pepsi);
        pepsi.setNext(cheetos);
        cheetos.setNext(doritos);
        doritos.setNext(kitkat);
        kitkat.setNext(snickers);


        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        vm.selectSnack("Snickers");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        vm.selectSnack("Coke");
        vm.insertMoney(1.00);
        vm.dispenseSnack();

        vm.selectSnack("Pepsi");
        vm.insertMoney(2.00);
        vm.dispenseSnack();

        vm.selectSnack("Cheetos");
        vm.insertMoney(2.00);
        vm.dispenseSnack();
    }
}
