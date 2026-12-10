package no_3;

public class Kubus {
    private double sisi;
    
    public void setSisi(double sisi){
       this.sisi = sisi;
    }
    public double hitungVolume(){
        return sisi * sisi * sisi;
    }
}
