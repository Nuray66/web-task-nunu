public class Task5 {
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

// task 1.1
class Student {

    private String ad;
    private String soyad;
    private double gpa;


    public Student(String ad, String soyad, double gpa) {
        this.ad = ad;
        this.soyad = soyad;
        this.gpa = gpa;
    }


    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;

        System.out.println(ad);
        System.out.println(soyad);
        System.out.println(gpa);
    }
}

//task 1.3 
class Exercise1_3 {
    public static void main(String[] args) {

        
        int seconds = 4000;
        int hours = seconds / 3600;                 
        int minutes = (seconds % 3600) / 60;         
        int remainingSeconds = seconds % 60;         

        System.out.println("1. " + seconds + " saniyə = " + hours + " saat, " + minutes + " dəqiqə, " + remainingSeconds + " saniyə");


       
        double celsius = 37.0;
        double fahrenheit = celsius * 9.0 / 5.0 + 32;
        System.out.println("2. " + celsius + " °C = " + fahrenheit + " °F");

        
        int expressionResult = 10 - 2 * 3 + 8 / 4 % 3;
        System.out.println("3. İfadənin nəticəsi: " + expressionResult);
    }
}