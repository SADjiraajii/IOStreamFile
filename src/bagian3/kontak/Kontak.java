/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian3.kontak;

public class Kontak {
    private String nama;
    private String nomor;
    
    public Kontak(String nama, String nomor) {
        this.nama = nama;
        this.nomor = nomor;
    }
    
    public String getNama() {
        return nama;
    }
    
    public String getNomor() {
        return nomor;
    }
    
    public String keBaris() {
        return nama + ";" + nomor;
    }
    
    public String info() {
        return nama + " " + nomor;
    }
}
