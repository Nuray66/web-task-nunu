//task 1.3 
public class Exercise1_3 {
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