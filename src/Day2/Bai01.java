package Day2;

public class Bai01 {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("001", "An", 1_000_000);
        BankAccount b = new BankAccount("002", "Bình");

        a.deposit(500_000);
        a.withdraw(200_000);
        a.transfer(b, 300_000);
        System.out.println(a);
        System.out.println(b);

        System.out.println("--- Test trường hợp lỗi ---");
        test(() -> a.deposit(-5));
        test(() -> a.withdraw(99_000_000));
        test(() -> a.transfer(a, 100));
        test(() -> a.transfer(null, 100));
        test(() -> new BankAccount("", "X"));

        System.out.println("Sau các lệnh lỗi: " + a);
    }

    static void test(Runnable action) {
        try {
            action.run();
            System.out.println("❌ Không báo lỗi!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("✅ " + e.getMessage());
        }
    }
}

// Không có "public": được phép nằm chung file với Bai01
class BankAccount {
    private final String accountNumber;
    private String ownerName;
    private long balance;

    public BankAccount(String accountNumber, String ownerName, long initialBalance) {
        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Số tài khoản không được rỗng");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Số dư ban đầu không được âm");
        this.accountNumber = accountNumber;
        setOwnerName(ownerName);
        this.balance = initialBalance;
    }

    public BankAccount(String accountNumber, String ownerName) {
        this(accountNumber, ownerName, 0);
    }

    public void deposit(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Số tiền nạp phải > 0");
        balance += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Số tiền rút phải > 0");
        if (amount > balance) throw new IllegalStateException("Số dư không đủ");
        balance -= amount;
    }

    public void transfer(BankAccount to, long amount) {
        if (to == null) throw new IllegalArgumentException("Tài khoản nhận không được null");
        if (to == this) throw new IllegalArgumentException("Không thể chuyển cho chính mình");
        withdraw(amount);
        to.deposit(amount);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName()     { return ownerName; }
    public long getBalance()         { return balance; }

    public void setOwnerName(String ownerName) {
        if (ownerName == null || ownerName.isBlank())
            throw new IllegalArgumentException("Tên chủ tài khoản không được rỗng");
        this.ownerName = ownerName.trim();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %,d VND", accountNumber, ownerName, balance);
    }
}