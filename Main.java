public class Main {
    public static void main(String[] args) {



//task2.1



        String name = "Laptop";
        int quantity = 5 ;
        double unitPrice = 1200.50;
        boolean inStock = true;

        System.out.println("Mehsul: " + name);
        System.out.println("Say: " + quantity);
        System.out.println("Qiymet: " + unitPrice);
        System.out.println("Stokda var: " + inStock);

        int casted = (int) 7.9;
        long rounded = Math.round(7.9);

        System.out.println("Cast ile: " + casted);
        System.out.println("Math.round ile: " + rounded);

        byte b = (byte) 130;
        System.out.println("Byte neticesi: " + b);
    }
}