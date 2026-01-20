
package activity9.service;

import activity9.exception.*;
import activity9.model.BankAccount;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class BankAccountService {

    private static final Logger logger = LoggerFactory.getLogger(BankAccountService.class);

    // TODO 01 (completed): in-memory store for accounts
    private final Map<String, BankAccount> accounts = new HashMap<>();

    // =========================
    // Account Creation
    // =========================

    /**
     * Creates a new account with validation and logging.
     */
    public void createAccount(String accountNumber, String ownerName, double initialBalance)
            throws AccountAlreadyExistsException, InvalidAmountException, ValidationException {

        // TODO 02 (completed): INFO - creating account log
        logger.info("Creating account for owner: {}", ownerName == null ? "" : ownerName);

        // TODO 03 (completed): validate account number not null/empty
        if (accountNumber == null || accountNumber.isBlank()) {
            // TODO 04 (completed): WARN - account creation failed: account number is null or empty.
            logger.warn("Account creation failed: account number is null or empty.");
            // Exact message for RESULT line
            throw new ValidationException("Account number cannot be null or empty");
        }

        // TODO 05 (completed): validate owner name not null/empty
        if (ownerName == null || ownerName.isBlank()) {
            // TODO 06 (completed): WARN - owner name empty
            logger.warn("Account creation failed: owner name is null or empty.");
            // Notice the trailing period to match screenshot
            throw new ValidationException("Owner name cannot be null or empty.");
        }

        // TODO 07 (completed): validate initial balance non-negative
        if (initialBalance < 0) {
            // TODO 08 (completed): WARN - invalid initial balance {amount}
            logger.warn("Account creation failed: invalid initial balance {}", initialBalance);
            // Exact message for RESULT line
            throw new InvalidAmountException(
                    String.format("Minimum initial balance: 0.00 Received: %.2f", initialBalance));
        }

        // TODO 09 (completed): duplicate account check
        if (accounts.containsKey(accountNumber)) {
            // TODO 10 (completed): WARN - already exists
            logger.warn("Account creation failed: account {} already exists", accountNumber);
            // Exact message (no space after colon, 'exist' not 'exists') to match screenshot
            throw new AccountAlreadyExistsException("Account number already exist:" + accountNumber);
        }

        // TODO 11 (completed): create and store
        BankAccount account = new BankAccount(accountNumber, ownerName, initialBalance);
        accounts.put(accountNumber, account);

        // TODO 12 (completed): INFO - created successfully
        logger.info("Account {} created successfully for {}", accountNumber, ownerName);
    }

    // =========================
    // Transfer
    // =========================

    /**
     * Transfer with validations and parameterized logging. Throws domain exceptions with messages
     * matching the expected test output.
     */
    public void transfer(String fromAccountNo, String toAccountNo, double amount)
            throws InvalidAmountException, ValidationException, AccountNotFoundException, InsufficientFundsException {

        // TODO 13 (completed): INFO - transfer request log
        logger.info("Transfer request: {} -> {}, amount: {}", fromAccountNo, toAccountNo, amount);

        // TODO 14 (completed): amount must be positive
        if (amount <= 0) {
            // TODO 15 (completed): WARN - invalid amount
            logger.warn("Transfer failed: invalid amount {}", amount);
            throw new InvalidAmountException(
                    String.format("Transfer amount must be positive. Received: %.2f", amount));
        }

        // TODO 16 (completed): cannot transfer to same account
        if (fromAccountNo != null && fromAccountNo.equals(toAccountNo)) {
            // TODO 17 (completed): WARN - same source and destination
            logger.warn("Transfer failed: same source and destination account {}", fromAccountNo);
            throw new ValidationException("Cannot transfer from account " + fromAccountNo + " to itself.");
        }

        // TODO 18 (completed): existence check for source
        BankAccount from = accounts.get(fromAccountNo);
        if (from == null) {
            // TODO 19 (completed): WARN - source not found
            logger.warn("Transfer failed: source account {} not found", fromAccountNo);
            throw new AccountNotFoundException("Source account not found: " + fromAccountNo);
        }

        // TODO 20 (completed): existence check for destination
        BankAccount to = accounts.get(toAccountNo);
        if (to == null) {
            // TODO 21 (completed): WARN - destination not found
            logger.warn("Transfer failed: destination account {} not found", toAccountNo);
            throw new AccountNotFoundException("Destination account not found: " + toAccountNo);
        }

        // TODO 22 (completed): sufficient funds check
        if (from.getBalance() < amount) {
            // TODO 23 (completed): WARN with details but exception message only returns current balance
            logger.warn("Transfer failed: insufficient funds in account {}. Balance: {}, Required: {}",
                    from.getAccountNumber(), from.getBalance(), amount);
            throw new InsufficientFundsException(from.getBalance());
        }

        // TODO 24 (completed): perform transfer (withdraw/deposit)
        from.withdraw(amount);
        to.deposit(amount);

        // TODO 25 (completed): INFO - success
        logger.info("Transfer successful: {} -> {}, amount: {}", fromAccountNo, toAccountNo, amount);
    }

    // =========================
    // Helpers (used in testing or extensions)
    // =========================

    // TODO 26 (completed): helper to get balance
    public double getBalance(String accountNumber) throws AccountNotFoundException {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null) {
            // TODO 27 (completed): throw if missing
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        }
        // TODO 28 (completed): return value
        return acc.getBalance();
    }

    // TODO 29 (completed): expose existence for tests
    public boolean exists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    // TODO 30 (completed): reset (useful if you want to rerun from a clean state)
    public void clearAll() {
        accounts.clear();
    }
}
