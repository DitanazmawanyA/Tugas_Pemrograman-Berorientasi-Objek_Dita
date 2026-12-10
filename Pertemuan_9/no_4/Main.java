package no_4;

public class Main {
    public static void main(String[] args) {
        Kucing k = new Kucing();
        
        k.nama = "Milo";
        System.out.println("Nama Hewan: " + k.display());
        k.makan();
    }
}
