package bagian3.kontak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class LatihanMandiri3 {

    public static class Kontak {
        private String nama;
        private String nomor;
        private String email;
        
        public Kontak(String nama, String nomor, String email) {
            this.nama = nama;
            this.nomor = nomor;
            this.email = email;
        }
        
        public String getNama() {
            return nama;
        }
        
        public String getNomor() {
            return nomor;
        }

        public String getEmail() {
            return email;
        }
        
        public String keBaris() {
            return nama + ";" + nomor + ";" + email;
        }
        
        public String info() {
            return nama + " - " + nomor + " (" + email + ")";
        }
    }

    public static class BukuKontak {
        private ArrayList<Kontak> daftar = new ArrayList<>();
        private String namaBerkas;
        
        public BukuKontak(String namaBerkas) {
            this.namaBerkas = namaBerkas;
        }
        
        public void tambahKontak(Kontak kontak) {
            daftar.add(kontak);
        }
        
        public void tampilkanSemua() {
            System.out.println("== Daftar Kontak ==");
            for (int i = 0; i < daftar.size(); i++) {
                Kontak k = daftar.get(i);
                System.out.println((i + 1) + ". " + k.info());
            }
        }
        
        public void simpanKeBerkas() {
            try (PrintWriter penulis = new PrintWriter(new FileWriter(namaBerkas))) {
                for (Kontak k : daftar) {
                    penulis.println(k.keBaris());
                }
                System.out.println("Kontak disimpan ke " + namaBerkas);
            } catch (IOException e) {
                System.out.println("Gagal menyimpan: " + e.getMessage());
            }
        }
        
        public void muatDariBerkas() {
            daftar.clear();
            try (BufferedReader pembaca = new BufferedReader(new FileReader(namaBerkas))) {
                String baris;
                while ((baris = pembaca.readLine()) != null) {
                    String[] bagian = baris.split(";");
                    if (bagian.length == 3) {
                        daftar.add(new Kontak(bagian[0], bagian[1], bagian[2]));
                    }
                }
                System.out.println("Kontak dimuat dari " + namaBerkas);
            } catch (IOException e) {
                System.out.println("Gagal memuat: " + e.getMessage());
            }
        }
        
        public int jumlahKontak() {
            return daftar.size();
        }

        public void cariKontak(String nama) {
            for (Kontak k : daftar) {
                if (k.getNama().equalsIgnoreCase(nama)) {
                    System.out.println("Ditemukan: " + k.info());
                    return;
                }
            }
            System.out.println("Kontak '" + nama + "' tidak ditemukan.");
        }

        public void hapusKontak(String nama) {
            Kontak targetDihapus = null;
            for (Kontak k : daftar) {
                if (k.getNama().equalsIgnoreCase(nama)) {
                    targetDihapus = k;
                    break;
                }
            }
            
            if (targetDihapus != null) {
                daftar.remove(targetDihapus);
                System.out.println("Kontak '" + nama + "' berhasil dihapus.");
                simpanKeBerkas();
            } else {
                System.out.println("Gagal menghapus! Kontak '" + nama + "' tidak ditemukan.");
            }
        }
    }

    public static void main(String[] args) {
        BukuKontak buku = new BukuKontak("kontak.txt");
        
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi@email.com"));
        buku.tambahKontak(new Kontak("Budi", "0822222", "budi@email.com"));
        buku.tambahKontak(new Kontak("Citra", "0833333", "citra@email.com"));
        
        System.out.println("--- DATA AWAL ---");
        buku.tampilkanSemua();
        buku.simpanKeBerkas();
        System.out.println();
        
        System.out.println("--- PENGUJIAN CARI KONTAK (No. 1) ---");
        buku.cariKontak("Budi");
        buku.cariKontak("Zaki");
        System.out.println();
        
        System.out.println("--- PENGUJIAN HAPUS KONTAK (No. 3) ---");
        buku.hapusKontak("Andi");
        System.out.println();
        
        System.out.println("--- MEMUAT ULANG DATA DARI BERKAS ---");
        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
        System.out.println("Jumlah kontak sekarang: " + bukuLain.jumlahKontak());
    }
}