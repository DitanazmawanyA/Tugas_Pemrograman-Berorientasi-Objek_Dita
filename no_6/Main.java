package no_6;

public class Main {
    public static void main(String[] args) {
        Komik k = new Komik(150, "Narito", "Masashi Kishimoto");
        Games g = new Games(5, "Minecraft", "Markus Persson");
        
        System.out.println("Informasi Komik: ");
        k.getInfoProduk();
        
        System.out.println();
        
        System.out.println("Informasi Games: ");
        g.getInfoProduk();
    }
}
