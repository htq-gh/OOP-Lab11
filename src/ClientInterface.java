import model.BankAccount;
import model.CheckingAccount;
import exceptions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClientInterface {

    private final List<BankAccount> accounts = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private long nextAccountNumber = 1;

    private List<String> options = List.of(
            "1 - Create account",
            "2 - Delete account",
            "3 - Make account deposit",
            "4 - Make account withdrawal",
            "5 - Print account info",
            "6 - Exit"
    );

    public void start() throws IOException {

        String option;
        while (true) {
            printMainMenu();
            option = scanner.next();

            try {
                switch (Integer.parseInt(option)) {
                    case 1:
                        addNewAccount();
                        break;
                    case 2:
                        deleteAccount();
                        break;
                    case 3:
                        deposit();
                        break;
                    case 4:
                        withdraw();
                        break;
                    case 5:
                        printInfo();
                        break;
                    case 6:
                        return;
                    default:
                        System.err.println("Please enter a valid choice.");
                }
            } catch (AccountException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.err.println(("Error: Invalid number"));
            }
        }

    }

    private void printMainMenu() throws IOException {
        System.out.println("\n****************");
        System.out.println("Banking system: ");
        System.out.println("****************");
        options.forEach(System.out::println);
        System.out.print("\n>>> Choose your option: ");
    }

    private BankAccount authenticate(Long userId, String password) {

        for (BankAccount account : accounts)
            if (account.getUserId() == userId) {
                if (!account.getUserPassword().equals(password))
                    throw new IncorrectPasswordException("Incorrect password");
                return account;
            }

        throw new AccountNotFoundException("Account not found");
    }

    private void addNewAccount() {

        System.out.println("\n****************");
        System.out.println("Creating new account: ");
        System.out.println("****************");

        System.out.print(">>> Enter customer name: ");
        String name = scanner.next();
        System.out.print(">>> Enter user id: ");
        Long userId = Long.parseLong(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();
        System.out.print(">>> Confirm password: ");
        String confirmPassword = scanner.next();

        for (BankAccount account : accounts)
            if (account.getUserId() == userId)
                throw new ExistingUIDException("User ID already exists");

        if (!password.equals(confirmPassword))
            throw new IncorrectPasswordException("Passwords do not match");

        BankAccount account = new CheckingAccount(name, nextAccountNumber, userId, password);
        accounts.add(account);
        nextAccountNumber++;
        System.out.println("Account successfully created");
    }

    private void deleteAccount() {

        System.out.println("\n****************");
        System.out.println("Deleting account: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        Long userId = Long.parseLong(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();

        BankAccount account = authenticate(userId, password);

        if (account.getAccountBalance() != 0)
            throw new NonZeroBalanceException("Cannot delete account with non-zero balance");
        accounts.remove(account);
        System.out.println("Account successfully deleted");
    }

    private void deposit() {

        System.out.println("\n****************");
        System.out.println("Making a deposit: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        Long userId = Long.parseLong(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();

        BankAccount account = authenticate(userId, password);

        System.out.print(">>> Enter amount: ");
        Double amount = Double.parseDouble(scanner.next());

        account.deposit(amount);
        System.out.println("Deposit successfully completed");
    }

    private void withdraw() {

        System.out.println("\n****************");
        System.out.println("Making a withdrawal: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        Long userId = Long.parseLong(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();

        BankAccount account = authenticate(userId, password);

        System.out.print(">>> Enter amount: ");
        double amount = Double.parseDouble(scanner.next());

        account.withdraw(amount);
        System.out.println("Withdrawal successfully completed");
    }

    private void printInfo() {

        System.out.println("\n****************");
        System.out.println("Printing account info: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        Long userId = Long.parseLong(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();

        CheckingAccount account = (CheckingAccount) authenticate(userId,password);

        System.out.println("\nAccount info: ");

        System.out.println(" - customer name: " + account.getCustomerName());
        System.out.println(" - account number: " + account.getAccountNumber());
        System.out.println(" - account balance: " + account.getAccountBalance());
        System.out.println(" - account type: Checking");
        System.out.println(" - account daily withdrawal limit: " + account.getDailyWithdrawalLimit());

        System.out.print("\nPress Enter to return to main menu...");

        try {
            System.in.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



}