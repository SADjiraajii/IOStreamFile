/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Elektronik", "Pakaian", "Makanan"};
        System.out.println("=== KATEGORI TOKO ===");
        for (String kat : kategori) {
            System.out.println("- " + kat);
        }
        System.out.println();

        Gudang gudangPusat = new Gudang("barang.txt");
        gudangPusat.tambahBarang(new Barang("Laptop", 7500000, 5));
        gudangPusat.tambahBarang(new Barang("Smartphone", 3500000, 10));
        gudangPusat.tambahBarang(new Barang("Kemeja Flanel", 150000, 25));
        gudangPusat.tambahBarang(new Barang("Earphone Wireless", 300000, 15));
        gudangPusat.tambahBarang(new Barang("Keripik Kentang", 15000, 50));

        gudangPusat.tampilkanSemua();
        gudangPusat.simpanKeBerkas();
        System.out.println();

        Gudang gudangCabang = new Gudang("barang.txt");
        gudangCabang.muatDariBerkas();
        gudangCabang.tampilkanSemua();
        
        System.out.println("Total Nilai Persediaan Barang: Rp" + gudangCabang.totalNilai());
    }
}