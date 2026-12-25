import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// KONUSUN 1 CI SUAL HELLI
class Task1 {
    public static double toFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {
        System.out.printf("%5s %8s%n", "C", "F");
        for (int c = -20; c <= 40; c += 5) {
            System.out.printf("%5d %8.1f%n", c, toFahrenheit(c));
        }
    }
}

// KONUSUN 2 CI SUAL HELLI
class Task2 {
    public static void checkPassword(String password) {
        boolean length = password.length() >= 8;
        boolean upper = false, lower = false, digit = false, symbol = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) upper = true;
            else if (Character.isLowerCase(ch)) lower = true;
            else if (Character.isDigit(ch)) digit = true;
            else symbol = true;
        }

        int score = 0;
        if (length) score++;
        if (upper) score++;
        if (lower) score++;
        if (digit) score++;
        if (symbol) score++;

        String strength = score <= 2 ? "Weak" : score <= 4 ? "Medium" : "Strong";
        System.out.println("Score: " + score + "/5 -> " + strength);

        String missing = "";
        if (!length) missing += "at least 8 characters, ";
        if (!upper) missing += "uppercase letter, ";
        if (!lower) missing += "lowercase letter, ";
        if (!digit) missing += "digit, ";
        if (!symbol) missing += "symbol, ";

        if (missing.isEmpty()) System.out.println("Missing: none");
        else System.out.println("Missing: " + missing.substring(0, missing.length() - 2));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Password: ");
        checkPassword(input.nextLine());
        input.close();
    }
}

// KONUSUN 3 CU SUAL HELLI
class Task3 {
    public static void playGame() {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(50) + 1;
        int triesLeft = 6;
        boolean won = false;

        while (triesLeft > 0 && !won) {
            System.out.print("Guess (1-50): ");
            int guess;

            try {
                guess = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter an integer.");
                continue;
            }

            if (guess < 1 || guess > 50) {
                System.out.println("Guess must be between 1 and 50.");
                continue;
            }

            triesLeft--;

            if (guess == number) {
                won = true;
                System.out.println("Correct! Tries used: " + (6 - triesLeft));
            } else if (guess < number) {
                System.out.println("Higher. " + triesLeft + " tries left.");
            } else {
                System.out.println("Lower. " + triesLeft + " tries left.");
            }
        }

        if (!won) System.out.println("You lost. The number was " + number);
        input.close();
    }

    public static void main(String[] args) {
        playGame();
    }
}

// KONUSUN 4 CU SUAL HELLI
class Task4 {
    public static void printReceipt(String[] items, double[] prices, int[] quantities) {
        double subtotal = 0;
        System.out.printf("%-15s %8s %5s %10s%n", "Item", "Price", "Qty", "Total");

        for (int i = 0; i < items.length; i++) {
            double lineTotal = prices[i] * quantities[i];
            subtotal += lineTotal;
            System.out.printf("%-15s %8.2f %5d %10.2f%n",
                    items[i], prices[i], quantities[i], lineTotal);
        }

        double discount = subtotal > 100 ? subtotal * 0.10 : 0;
        System.out.printf("%-30s %10.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-30s %10.2f%n", "Discount (10%):", -discount);
        System.out.printf("%-30s %10.2f%n", "Total:", subtotal - discount);
    }

    public static void main(String[] args) {
        String[] items = {"Notebook", "Backpack", "Pen", "Book", "Pencil"};
        double[] prices = {3.50, 45.00, 1.50, 25.00, 0.50};
        int[] quantities = {4, 1, 10, 2, 5};
        printReceipt(items, prices, quantities);
    }
}

// KONUSUN 5 CI SUAL HELLI
class Task5 {
    public static void analyzeText(String text) {
        int vowels = 0, consonants = 0, digits = 0, spaces = 0;
        String vowelLetters = "aeiou";

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (Character.isDigit(ch)) digits++;
            else if (ch == ' ') spaces++;
            else if (Character.isLetter(ch)) {
                if (vowelLetters.indexOf(ch) >= 0) vowels++;
                else consonants++;
            }
        }

        String trimmed = text.trim();
        String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");
        String longestWord = "";

        for (String word : words) {
            if (word.length() > longestWord.length()) longestWord = word;
        }

        System.out.println("Words: " + words.length);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Longest word: " + longestWord);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Text: ");
        analyzeText(input.nextLine());
        input.close();
    }
}

// KONUSUN 6 CI SUAL HELLI
class Task6 {
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int[] primeFactors(int n) {
        int[] factors = new int[32];
        int count = 0;

        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            while (n % divisor == 0) {
                if (isPrime(divisor)) factors[count++] = divisor;
                n /= divisor;
            }
        }

        if (n > 1) factors[count++] = n;
        return Arrays.copyOf(factors, count);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number: ");

        try {
            int number = Integer.parseInt(input.nextLine());

            if (number < 2) {
                System.out.println("Please enter a number greater than or equal to 2.");
            } else {
                int[] factors = primeFactors(number);
                for (int i = 0; i < factors.length; i++) {
                    if (i > 0) System.out.print(" x ");
                    System.out.print(factors[i]);
                }
                System.out.println();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Enter an integer.");
        }

        input.close();
    }
}

// KONUSUN 7 CI SUAL HELLI
class Task7 {
    public static double studentAverage(int[][] scores, int student) {
        int sum = 0;
        for (int j = 0; j < scores[student].length; j++) sum += scores[student][j];
        return (double) sum / scores[student].length;
    }

    public static double subjectAverage(int[][] scores, int subject) {
        int sum = 0;
        for (int i = 0; i < scores.length; i++) sum += scores[i][subject];
        return (double) sum / scores.length;
    }

    public static void analyzeGrades(int[][] scores) {
        int bestStudent = 0, hardestSubject = 0;
        System.out.println("Student averages:");

        for (int i = 0; i < scores.length; i++) {
            double average = studentAverage(scores, i);
            System.out.printf("Student %d: %.1f%n", i + 1, average);
            if (average > studentAverage(scores, bestStudent)) bestStudent = i;
        }

        System.out.println("Subject averages:");

        for (int j = 0; j < scores[0].length; j++) {
            double average = subjectAverage(scores, j);
            System.out.printf("Subject %d: %.1f%n", j + 1, average);
            if (average < subjectAverage(scores, hardestSubject)) hardestSubject = j;
        }

        System.out.println("Best student: " + (bestStudent + 1));
        System.out.println("Hardest subject: " + (hardestSubject + 1));
    }

    public static void main(String[] args) {
        int[][] scores = {
            {80, 85, 88},
            {70, 72, 73},
            {90, 90, 90},
            {65, 65, 65}
        };
        analyzeGrades(scores);
    }
}

// KONUSUN 8 CI SUAL HELLI
class Task8 {
    public static int judge(char player, char computer) {
        if (player == computer) return 0;

        return switch (player) {
            case 'r' -> computer == 's' ? 1 : -1;
            case 'p' -> computer == 'r' ? 1 : -1;
            case 's' -> computer == 'p' ? 1 : -1;
            default -> 0;
        };
    }

    public static void playGame() {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        char[] moves = {'r', 'p', 's'};
        int playerScore = 0, computerScore = 0;

        while (playerScore < 3 && computerScore < 3) {
            System.out.print("Your move (r/p/s): ");
            String line = input.nextLine().trim().toLowerCase();

            if (line.length() != 1 || "rps".indexOf(line.charAt(0)) < 0) {
                System.out.println("Invalid move. Enter r, p or s.");
                continue;
            }

            char player = line.charAt(0);
            char computer = moves[random.nextInt(3)];
            System.out.println("Computer chose " + computer + ".");

            int result = judge(player, computer);

            if (result == 1) {
                playerScore++;
                System.out.println("You win the round.");
            } else if (result == -1) {
                computerScore++;
                System.out.println("Computer wins the round.");
            } else {
                System.out.println("Draw.");
            }

            System.out.println("Score: " + playerScore + "-" + computerScore);
        }

        System.out.println(playerScore == 3 ? "You win the game!" : "Computer wins the game!");
        input.close();
    }

    public static void main(String[] args) {
        playGame();
    }
}

// KONUSUN 9 CU SUAL HELLI
class Task9 {
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

    public static boolean isFull(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }

    public static boolean isWin(char[][] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false;
    }

    public static int readNumber(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter an integer.");
            }
        }
    }

    public static void playGame() {
        Scanner input = new Scanner(System.in);
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';

        char player = 'X';

        while (true) {
            printBoard(board);
            System.out.println("Player " + player + "'s turn.");

            int row = readNumber(input, "Row (1-3): ");
            int col = readNumber(input, "Column (1-3): ");

            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Invalid position. Enter numbers from 1 to 3.");
                continue;
            }

            if (board[row - 1][col - 1] != ' ') {
                System.out.println("That square is already taken.");
                continue;
            }

            board[row - 1][col - 1] = player;

            if (isWin(board, player)) {
                printBoard(board);
                System.out.println(player + " wins!");
                break;
            }

            if (isFull(board)) {
                printBoard(board);
                System.out.println("Draw.");
                break;
            }

            player = player == 'X' ? 'O' : 'X';
        }

        input.close();
    }

    public static void main(String[] args) {
        playGame();
    }
}

// KONUSUN 10 CU SUAL HELLI
class Task10 {
    private static final String PIN = "1234";
    private static final Scanner input = new Scanner(System.in);
    private static double balance = 500.0;
    private static final String[] transactions = new String[5];
    private static int transactionCount = 0;

    public static void addTransaction(String transaction) {
        if (transactionCount < 5) {
            for (int i = transactionCount; i > 0; i--)
                transactions[i] = transactions[i - 1];
            transactions[0] = transaction;
            transactionCount++;
        } else {
            for (int i = 4; i > 0; i--)
                transactions[i] = transactions[i - 1];
            transactions[0] = transaction;
        }
    }

    public static void showBalance() {
        System.out.printf("Balance: %.2f AZN%n", balance);
    }

    public static void deposit() {
        System.out.print("Amount: ");

        try {
            double amount = Double.parseDouble(input.nextLine());

            if (!Double.isFinite(amount) || amount <= 0) {
                System.out.println("Deposit must be positive.");
                return;
            }

            balance += amount;
            addTransaction(String.format("Deposit: +%.2f AZN", amount));
            System.out.println("Deposit successful.");
            showBalance();
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    public static void withdraw() {
        System.out.print("Amount: ");

        try {
            double amount = Double.parseDouble(input.nextLine());

            if (!Double.isFinite(amount) || amount <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }

            if (amount % 10 != 0) {
                System.out.println("Amounts must be multiples of 10.");
                return;
            }

            if (amount > balance) {
                System.out.println("Insufficient balance.");
                return;
            }

            balance -= amount;
            addTransaction(String.format("Withdraw: -%.2f AZN", amount));
            System.out.println("Withdrawal successful.");
            showBalance();
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    public static void showStatement() {
        System.out.println("Mini-statement:");

        if (transactionCount == 0) {
            System.out.println("No transactions yet.");
            return;
        }

        for (int i = 0; i < transactionCount; i++)
            System.out.println(transactions[i]);
    }

    public static int readChoice() {
        System.out.print("Choice: ");
        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void showMenu() {
        System.out.println("\n=== ATM ===");
        System.out.println("1) Balance");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) Mini-statement");
        System.out.println("5) Quit");
    }

    public static boolean checkPin() {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter 4-digit PIN: ");
            String enteredPin = input.nextLine();

            if (enteredPin.matches("\\d{4}") && enteredPin.equals(PIN)) {
                System.out.println("Login successful.");
                return true;
            }

            System.out.println("Incorrect PIN. Attempts left: " + (3 - attempt));
        }

        System.out.println("Card blocked. Exiting.");
        return false;
    }

    public static void runATM() {
        if (!checkPin()) return;

        int choice;
        do {
            showMenu();
            choice = readChoice();

            switch (choice) {
                case 1 -> showBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> showStatement();
                case 5 -> System.out.println("Thank you. Goodbye!");
                default -> System.out.println("Invalid choice. Select 1-5.");
            }
        } while (choice != 5);
    }

    public static void main(String[] args) {
        runATM();
        input.close();
    }
}