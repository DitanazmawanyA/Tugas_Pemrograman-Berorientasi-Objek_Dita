package no_6;

public class Games extends Produk {
    double waktuMain;
    
    public Games(double waktuMain, String judul, String penulis){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    public void getInfoProduk(){
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain);
    }
}
