public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Check that bank account type is DEBIT
        // 3. Add amount to balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount!");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is allowed only for DEBIT accounts!");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive!");
        }

        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Check that bank account type is CREDIT
        // 3. Check that balance is enough
        // 4. Subtract amount from balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount!");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdraw is allowed only for CREDIT accounts!");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive!");
        }

        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough balance!");
        }

        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that both accounts are BankAccount objects
        // 2. Check that money goes from DEBIT account to CREDIT account
        // 3. Check that source account balance is enough
        // 4. Move money from source account to target account
                if (!(fromAccount instanceof BankAccount) ||
                !(toAccount instanceof BankAccount)) {
            throw new BankTransactionException("Both accounts must be BankAccount!");
        }

        BankAccount from = (BankAccount) fromAccount;
        BankAccount to = (BankAccount) toAccount;

        if (from.getBankAccountType() != BankAccountType.DEBIT ||
                to.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException(
                    "Transfer must be from DEBIT to CREDIT account!"
            );
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive!");
        }

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough balance!");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a BankAccount
        // 2. Return the bank account balance
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount!");
        }

        return account.getBalance();
    }
}
