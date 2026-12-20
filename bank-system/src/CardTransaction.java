public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        // TODO:
        // 1. Check that account is a CardAccount
        // 2. Check that the card is not BLOCKED
        // 3. Add amount to card balance
         if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount!");
        }

        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked!");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive!");
        }

        card.setBalance(card.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that account is a CardAccount
        // 2. Check that the card is not BLOCKED
        // 3. Check that balance is enough
        // 4. Subtract amount from card balance
                    throws BankTransactionException, InsufficientFundsException {

        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount!");
        }

        CardAccount card = (CardAccount) account;

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked!");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive!");
        }

        if (card.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough balance!");
        }

        card.setBalance(card.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        // TODO:
        // 1. Check that both accounts are CardAccount objects
        // 2. Check that the source card is not BLOCKED
        // 3. Check that the target card is not BLOCKED
        // 4. Check that source card balance is enough
        // 5. Move money from source card to target card
            throws BankTransactionException, InsufficientFundsException {

        if (!(fromAccount instanceof CardAccount) ||
                !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be CardAccount!");
        }

        CardAccount from = (CardAccount) fromAccount;
        CardAccount to = (CardAccount) toAccount;

        if (from.getCardStatus() == CardStatus.BLOCKED ||
                to.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("One of the cards is blocked!");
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
        // 1. Check that account is a CardAccount
        // 2. Return the card balance
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount!");
        }

        return account.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        // TODO:
        // Change card status to BLOCKED.
         if (cardAccount != null) {
            cardAccount.setCardStatus(CardStatus.BLOCKED);
        }
    }
}
