package thread;

public class Mother extends Thread {
    BankAccount bankAccount;

    public Mother(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void run() {
        // 입금 처리
        bankAccount.withDraw(5_000);
    }
}
