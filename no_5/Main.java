package no_5;

public class Main {
    public static void main(String[] args) {
        Komik k = new Komik("Naruto", "Masashi Kishimoto");
        Games g = new Games("Minecraft", "Markus Persson");
        
        System.out.println("Informasi Komik: ");
        k.getInfoProduk();
        
        System.out.println();
        
        System.out.println("Informasi Games: ");
        g.getInfoProduk();
    }
}
