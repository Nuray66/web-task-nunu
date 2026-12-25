// task 1.1

public class Student {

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