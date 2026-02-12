public class Test {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Богдан Молочкин");
        BankAccount acc2 = new BankAccount("Иван Петров");

        System.out.println("Имя acc1: " + acc1.getOwnerName());
        System.out.println("Имя acc2: " + acc2.getOwnerName());

        System.out.println("Дата открытия acc1: " + acc1.getOpening_date());

        System.out.println("acc1 пополнить(500): " + acc1.deposit(500));
        System.out.println("Баланс acc1: " + acc1.getBalance());
        System.out.println("acc1 пополнить(-100): " + acc1.deposit(-100));
        System.out.println("Баланс acc1: " + acc1.getBalance());

        System.out.println("acc1 снять(200): " + acc1.withdraw(200));
        System.out.println("Баланс acc1: " + acc1.getBalance());
        System.out.println("acc1 снять(1000): " + acc1.withdraw(1000));
        System.out.println("Баланс acc1: " + acc1.getBalance());

        System.out.println("Баланс acc2 до перевода: " + acc2.getBalance());
        boolean transferResult = acc1.transfer(acc2, 150);
        System.out.println("acc1 перевод(acc2, 150): " + transferResult);
        System.out.println("Баланс acc1 после перевода: " + acc1.getBalance());
        System.out.println("Баланс acc2 после перевода: " + acc2.getBalance());

        System.out.println("acc1 перевод(acc2, 1000): " + acc1.transfer(acc2, 1000));
        System.out.println("acc1 перевод(acc2, -50): " + acc1.transfer(acc2, -50));

        acc2.setBlocked(true);
        System.out.println("acc2 заблокирован: " + acc2.isBlocked());
        System.out.println("acc1 перевод(acc2, 50): " + acc1.transfer(acc2, 50));
        System.out.println("Баланс acc1: " + acc1.getBalance());
        System.out.println("Баланс acc2: " + acc2.getBalance());

        acc1.setBlocked(true);
        System.out.println("acc1 заблокирован: " + acc1.isBlocked());
        System.out.println("acc1 снять(10): " + acc1.withdraw(10));
    }
}
