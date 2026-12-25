import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

// task 1
class Task1 {
    public static void main(String[] args) {
        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("Elsever");
        nameList.add("Sevinc");
        nameList.add("Leyla");
        nameList.add("Eldeniz");
        nameList.add("Gunel");

        Scanner input = new Scanner(System.in);

        System.out.print("Enter index: ");
        try {
            int pos = input.nextInt();
            String found = nameList.get(pos);
            System.out.println("Result: " + found);
        } catch (InputMismatchException ex) {
            System.out.println("Please enter a valid number.");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("No such index. Enter a number between 0 and 4.");
        } finally {
            input.close();
        }
    }
}

// task 2
class Task2 {
    public static void main(String[] args) {
        String[] data = {"12", "7", "abc", "20", "3.5", "9"};
        ArrayList<Integer> numbers = new ArrayList<>();

        for (String item : data) {
            try {
                int value = Integer.parseInt(item);
                numbers.add(value);
            } catch (NumberFormatException ex) {
                System.out.println("Skipped: " + item);
            }
        }

        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        double avg = (double) total / numbers.size();

        System.out.println("List: " + numbers);
        System.out.println("Sum: " + total);
        System.out.println("Average: " + avg);
    }
}

// task 3
class Task3 {

    static HashMap<String, String> phoneBook = new HashMap<>();

    static String findPhone(String name) {
        if (!phoneBook.containsKey(name)) {
            throw new IllegalArgumentException("Contact not found: " + name);
        }
        return phoneBook.get(name);
    }

    public static void main(String[] args) {
        phoneBook.put("Elsever", "050-111-22-33");
        phoneBook.put("Sevinc", "055-222-33-44");
        phoneBook.put("Eldeniz", "070-333-44-55");
        phoneBook.put("Gunel", "051-444-55-66");

        try {
            System.out.println("Elsever: " + findPhone("Elsever"));
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        try {
            System.out.println("Murad: " + findPhone("Murad"));
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

// task 4
class Task4 {

    static HashMap<String, Integer> countWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            throw new IllegalArgumentException("Sentence must not be null or empty");
        }

        HashMap<String, Integer> counter = new HashMap<>();
        String[] parts = sentence.split(" ");

        for (String w : parts) {
            int old = counter.getOrDefault(w, 0);
            counter.put(w, old + 1);
        }
        return counter;
    }

    public static void main(String[] args) {
        String text = "java is fun and java is powerful";

        try {
            HashMap<String, Integer> result = countWords(text);
            for (String key : result.keySet()) {
                System.out.println(key + " -> " + result.get(key));
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

// task 5
class Task5 {
    public static void main(String[] args) {
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("apple", 50);
        stock.put("pear", 0);
        stock.put("banana", 30);

        for (String product : stock.keySet()) {
            try {
                int qty = stock.get(product);
                int result = 100 / qty;
                System.out.println(product + ": " + result);
            } catch (ArithmeticException ex) {
                System.out.println(product + ": quantity is zero, cannot calculate");
            } finally {
                System.out.println(product + " checked");
            }
        }
    }
}