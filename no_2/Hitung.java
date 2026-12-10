package no_2;

public class Hitung extends Segitiga {
    public Hitung(double alas, double tinggi){
        super(alas, tinggi);
    }
    public double hitungLuas(){
        return alas * tinggi/ 2;
    }
}
