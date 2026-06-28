/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri {
    public static void main(String[] args) {
        try {
            File berkasLaporan = new File("laporan.txt");
            if (berkasLaporan.exists()) {
                System.out.println("Berkas laporan.txt ada, ukuran: " + berkasLaporan.length() + " byte");
            } else {
                System.out.println("Berkas laporan.txt tidak ditemukan.");
            }

            File folderArsip = new File("arsip");
            if (folderArsip.mkdir()) {
                System.out.println("Folder 'arsip' berhasil dibuat.");
            } else {
                System.out.println("Folder 'arsip' gagal dibuat atau sudah ada.");
            }

            File berkasSementara = new File("sementara.txt");
            if (berkasSementara.createNewFile()) {
                System.out.println("File 'sementara.txt' berhasil dibuat.");
            }
            System.out.println("Sebelum dihapus, apakah ada? " + berkasSementara.exists());
            
            if (berkasSementara.delete()) {
                System.out.println("File 'sementara.txt' berhasil dihapus.");
            }
            System.out.println("Sesudah dihapus, apakah ada? " + berkasSementara.exists());

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan operasi file: " + e.getMessage());
        }
    }
}
