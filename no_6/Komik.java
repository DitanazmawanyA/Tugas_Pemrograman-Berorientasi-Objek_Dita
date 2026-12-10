package no_6;

public class Komik extends Produk {
    int jumlahHalaman;
    
    public Komik(int jumlahHalaman, String judul, String penulis){
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    public void getInfoProduk(){
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}
