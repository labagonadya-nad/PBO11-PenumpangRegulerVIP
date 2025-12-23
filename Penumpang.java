
import java.util.Scanner;



abstract class Penumpang {
    protected String nama;
    protected String noTiket;
    protected String tujuan;
    protected int umur;
    
    public Penumpang(String nama, String noTiket, String tujuan, int umur) {
        this.nama = nama;
        this.noTiket = noTiket;
        this.tujuan = tujuan;
        this.umur = umur;
        
    }
    
    public abstract double hitungHargaTiket();
    
    public void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No Tiket    : " + noTiket);
        System.out.println("Tujuan      : " + tujuan);
        System.out.println("Umur        : " + umur);
    }
        
    public void tampilkanData(boolean tampilHarga) {
        tampilkanData();
        if (tampilHarga) {        
            System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
        }
    }
}

    class PenumpangReguler extends Penumpang {
        public PenumpangReguler(String nama, String noTiket, String tujuan, int umur) {
            super(nama, noTiket, tujuan, umur);
        }

    @Override
    public double hitungHargaTiket() {
      return 50000;
    }
     }

     class PenumpangVIP extends Penumpang {
         public PenumpangVIP(String nama, String noTiket, String tujuan, int umur) {
             super(nama, noTiket, tujuan, umur);
         }

    @Override
    public double hitungHargaTiket() {
            return 100000;
        }
      }
   
     class InputPenumpang {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
            System.out.println("Nama Penumpang : ");
            String nama = input.nextLine();
            
            System.out.println("Nomor Tiket : ");
            String nomorTiket = input.nextLine();
            
            System.out.println("Tujuan : ");
            String tujuan = input.nextLine();
            
            System.out.println("Umur : ");
            int umur = input.nextInt();
            
            System.out.println("Jenis ( 1. Reguler, 2. VIP): ");
            int jenis = input.nextInt();    
            
            Penumpang penumpang;
            
            if (jenis == 1) {
                penumpang = new PenumpangReguler(nama, nomorTiket, tujuan, umur);
            } else {
                penumpang = new PenumpangVIP(nama, nomorTiket, tujuan, umur);
            }
                System.out.println("\n***** DATA PENUMPANG *****");
                penumpang.tampilkanData(true);
        }
     }
      
    
