import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public class SimpleBankingSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String ACCOUNT_HOLDER = "Nharl Obregon";
    private static final String ACCOUNT_NUMBER = "1234567890";
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final int MAX_TRANSACTIONS = 20;

    private static String pin = "1234";
    private static BigDecimal balance = new BigDecimal("5000.00");
    private static int transactionCount = 0;

    private static String transactionType1;
    private static BigDecimal transactionAmount1;
    private static String transactionType2;
    private static BigDecimal transactionAmount2;
    private static String transactionType3;
    private static BigDecimal transactionAmount3;
    private static String transactionType4;
    private static BigDecimal transactionAmount4;
    private static String transactionType5;
    private static BigDecimal transactionAmount5;
    private static String transactionType6;
    private static BigDecimal transactionAmount6;
    private static String transactionType7;
    private static BigDecimal transactionAmount7;
    private static String transactionType8;
    private static BigDecimal transactionAmount8;
    private static String transactionType9;
    private static BigDecimal transactionAmount9;
    private static String transactionType10;
    private static BigDecimal transactionAmount10;
    private static String transactionType11;
    private static BigDecimal transactionAmount11;
    private static String transactionType12;
    private static BigDecimal transactionAmount12;
    private static String transactionType13;
    private static BigDecimal transactionAmount13;
    private static String transactionType14;
    private static BigDecimal transactionAmount14;
    private static String transactionType15;
    private static BigDecimal transactionAmount15;
    private static String transactionType16;
    private static BigDecimal transactionAmount16;
    private static String transactionType17;
    private static BigDecimal transactionAmount17;
    private static String transactionType18;
    private static BigDecimal transactionAmount18;
    private static String transactionType19;
    private static BigDecimal transactionAmount19;
    private static String transactionType20;
    private static BigDecimal transactionAmount20;

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("      SIMPLE BANKING SYSTEM");
        System.out.println("==================================");
        System.out.println("Welcome! Please log in to continue.");

        if (!login()) {
            return;
        }

        boolean loggedOut = false;
        while (!loggedOut) {
            displayMenu();
            String choice = readInput("Enter your choice: ");
            if (choice == null) {
                break;
            }

            switch (choice) {
                case "1":
                    checkBalance();
                    pressEnterToContinue();
                    break;
                case "2":
                    depositMoney();
                    pressEnterToContinue();
                    break;
                case "3":
                    withdrawMoney();
                    pressEnterToContinue();
                    break;
                case "4":
                    viewTransactionHistory();
                    pressEnterToContinue();
                    break;
                case "5":
                    changePin();
                    pressEnterToContinue();
                    break;
                case "6":
                    System.out.println("Thank you for banking with us, " + ACCOUNT_HOLDER + ".");
                    System.out.println("Goodbye!");
                    loggedOut = true;
                    break;
                default:
                    System.out.println("Invalid menu option. Please choose a number from 1 to 6.");
                    pressEnterToContinue();
                    break;
            }
        }
    }

    private static boolean login() {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            String enteredAccountNumber = readInput("Account number: ");
            if (enteredAccountNumber == null) {
                return false;
            }

            String enteredPin = readInput("PIN: ");
            if (enteredPin == null) {
                return false;
            }

            if (ACCOUNT_NUMBER.equals(enteredAccountNumber) && pin.equals(enteredPin)) {
                System.out.println("Login successful. Welcome, " + ACCOUNT_HOLDER + "!");
                return true;
            }

            int attemptsRemaining = MAX_LOGIN_ATTEMPTS - attempt;
            if (attemptsRemaining == 0) {
                System.out.println("Incorrect account number or PIN.");
                System.out.println("You have used all login attempts. The application will now close.");
            } else {
                System.out.println("Incorrect account number or PIN. Attempts remaining: "
                        + attemptsRemaining + ".");
            }
        }
        return false;
    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("------------- MAIN MENU ------------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Transaction History");
        System.out.println("5. Change PIN");
        System.out.println("6. Logout");
        System.out.println("------------------------------------");
    }

    private static void checkBalance() {
        System.out.println();
        System.out.println("Account holder: " + ACCOUNT_HOLDER);
        printBalance();
    }

    private static void depositMoney() {
        System.out.println();
        if (transactionCount == MAX_TRANSACTIONS) {
            System.out.println("Transaction history is full. No further transactions can be processed.");
            return;
        }

        BigDecimal amount = readAmount("Enter the amount to deposit: ");
        if (amount == null) {
            return;
        }

        balance = balance.add(amount);
        recordTransaction("Deposit", amount);
        System.out.println("Deposit successful.");
        printBalance();
    }

    private static void withdrawMoney() {
        System.out.println();
        if (transactionCount == MAX_TRANSACTIONS) {
            System.out.println("Transaction history is full. No further transactions can be processed.");
            return;
        }

        BigDecimal amount = readAmount("Enter the amount to withdraw: ");
        if (amount == null) {
            return;
        }
        if (amount.compareTo(balance) > 0) {
            System.out.println("Withdrawal declined. Insufficient funds.");
            return;
        }

        balance = balance.subtract(amount);
        recordTransaction("Withdrawal", amount);
        System.out.println("Withdrawal successful.");
        printBalance();
    }

    private static BigDecimal readAmount(String prompt) {
        String enteredAmount = readInput(prompt);
        if (enteredAmount == null) {
            return null;
        }

        try {
            BigDecimal amount = new BigDecimal(enteredAmount).setScale(2, RoundingMode.UNNECESSARY);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Invalid amount. Enter an amount greater than zero.");
                return null;
            }
            return amount;
        } catch (NumberFormatException | ArithmeticException exception) {
            System.out.println("Invalid amount. Enter a positive amount with no more than two decimal places.");
            return null;
        }
    }

    private static void viewTransactionHistory() {
        System.out.println();
        System.out.println("-------- TRANSACTION HISTORY --------");
        if (transactionCount == 0) {
            System.out.println("No transactions have been recorded.");
        } else {
            if (transactionCount >= 1) {
                printTransaction(1, transactionType1, transactionAmount1);
            }
            if (transactionCount >= 2) {
                printTransaction(2, transactionType2, transactionAmount2);
            }
            if (transactionCount >= 3) {
                printTransaction(3, transactionType3, transactionAmount3);
            }
            if (transactionCount >= 4) {
                printTransaction(4, transactionType4, transactionAmount4);
            }
            if (transactionCount >= 5) {
                printTransaction(5, transactionType5, transactionAmount5);
            }
            if (transactionCount >= 6) {
                printTransaction(6, transactionType6, transactionAmount6);
            }
            if (transactionCount >= 7) {
                printTransaction(7, transactionType7, transactionAmount7);
            }
            if (transactionCount >= 8) {
                printTransaction(8, transactionType8, transactionAmount8);
            }
            if (transactionCount >= 9) {
                printTransaction(9, transactionType9, transactionAmount9);
            }
            if (transactionCount >= 10) {
                printTransaction(10, transactionType10, transactionAmount10);
            }
            if (transactionCount >= 11) {
                printTransaction(11, transactionType11, transactionAmount11);
            }
            if (transactionCount >= 12) {
                printTransaction(12, transactionType12, transactionAmount12);
            }
            if (transactionCount >= 13) {
                printTransaction(13, transactionType13, transactionAmount13);
            }
            if (transactionCount >= 14) {
                printTransaction(14, transactionType14, transactionAmount14);
            }
            if (transactionCount >= 15) {
                printTransaction(15, transactionType15, transactionAmount15);
            }
            if (transactionCount >= 16) {
                printTransaction(16, transactionType16, transactionAmount16);
            }
            if (transactionCount >= 17) {
                printTransaction(17, transactionType17, transactionAmount17);
            }
            if (transactionCount >= 18) {
                printTransaction(18, transactionType18, transactionAmount18);
            }
            if (transactionCount >= 19) {
                printTransaction(19, transactionType19, transactionAmount19);
            }
            if (transactionCount >= 20) {
                printTransaction(20, transactionType20, transactionAmount20);
            }
        }
        printBalance();
        System.out.println("-------------------------------------");
    }

    private static void printTransaction(int number, String type, BigDecimal amount) {
        System.out.printf(Locale.US, "%2d. %-10s ₱%,.2f%n", number, type, amount);
    }

    private static void recordTransaction(String type, BigDecimal amount) {
        switch (transactionCount) {
            case 0:
                transactionType1 = type;
                transactionAmount1 = amount;
                break;
            case 1:
                transactionType2 = type;
                transactionAmount2 = amount;
                break;
            case 2:
                transactionType3 = type;
                transactionAmount3 = amount;
                break;
            case 3:
                transactionType4 = type;
                transactionAmount4 = amount;
                break;
            case 4:
                transactionType5 = type;
                transactionAmount5 = amount;
                break;
            case 5:
                transactionType6 = type;
                transactionAmount6 = amount;
                break;
            case 6:
                transactionType7 = type;
                transactionAmount7 = amount;
                break;
            case 7:
                transactionType8 = type;
                transactionAmount8 = amount;
                break;
            case 8:
                transactionType9 = type;
                transactionAmount9 = amount;
                break;
            case 9:
                transactionType10 = type;
                transactionAmount10 = amount;
                break;
            case 10:
                transactionType11 = type;
                transactionAmount11 = amount;
                break;
            case 11:
                transactionType12 = type;
                transactionAmount12 = amount;
                break;
            case 12:
                transactionType13 = type;
                transactionAmount13 = amount;
                break;
            case 13:
                transactionType14 = type;
                transactionAmount14 = amount;
                break;
            case 14:
                transactionType15 = type;
                transactionAmount15 = amount;
                break;
            case 15:
                transactionType16 = type;
                transactionAmount16 = amount;
                break;
            case 16:
                transactionType17 = type;
                transactionAmount17 = amount;
                break;
            case 17:
                transactionType18 = type;
                transactionAmount18 = amount;
                break;
            case 18:
                transactionType19 = type;
                transactionAmount19 = amount;
                break;
            case 19:
                transactionType20 = type;
                transactionAmount20 = amount;
                break;
            default:
                return;
        }
        transactionCount++;
    }

    private static void changePin() {
        System.out.println();
        String currentPin = readInput("Enter your current PIN: ");
        if (currentPin == null) {
            return;
        }
        if (!pin.equals(currentPin)) {
            System.out.println("PIN change unsuccessful. The current PIN is incorrect.");
            return;
        }

        String newPin = readInput("Enter a new four-digit PIN: ");
        if (newPin == null) {
            return;
        }
        if (!newPin.matches("\\d{4}")) {
            System.out.println("PIN change unsuccessful. The new PIN must contain exactly four digits.");
            return;
        }
        if (pin.equals(newPin)) {
            System.out.println("PIN change unsuccessful. Choose a PIN different from your current PIN.");
            return;
        }

        String confirmedPin = readInput("Confirm your new PIN: ");
        if (confirmedPin == null) {
            return;
        }
        if (!newPin.equals(confirmedPin)) {
            System.out.println("PIN change unsuccessful. The PIN confirmation does not match.");
            return;
        }

        pin = newPin;
        System.out.println("PIN changed successfully.");
    }

    private static void printBalance() {
        System.out.printf(Locale.US, "Current balance: ₱%,.2f%n", balance);
    }

    private static String readInput(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            return null;
        }
        return SCANNER.nextLine().trim();
    }

    private static void pressEnterToContinue() {
        System.out.println();
        System.out.println("Press Enter to continue...");
        if (SCANNER.hasNextLine()) {
            SCANNER.nextLine();
        }
    }
}
