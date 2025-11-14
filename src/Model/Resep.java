/*
 * Nama File   : Resep.java
 * Package     : model
 * Deskripsi   : Class model yang merepresentasikan 1 resep masakan.
 *               Menggunakan konsep enkapsulasi dan mendukung penyimpanan data (Serializable)
 * Dibuat oleh : [Nama Kamu]
 */

package model;

import java.io.Serializable;

/**
 * Class Resep berfungsi sebagai blueprint (cetakan) objek resep masakan.
 * Menerapkan konsep **enkapsulasi** dan **serialisasi**.
 */
public class Resep implements Serializable {

    // =============================
    // 🔒 Atribut private (enkapsulasi)
    // =============================
    private String nama;     // Nama resep
    private String bahan;    // Daftar bahan-bahan
    private String langkah;  // Langkah-langkah memasak

    /**
     * Konstruktor Resep
     * @param nama    Nama resep masakan
     * @param bahan   Daftar bahan-bahan
     * @param langkah Langkah-langkah memasak
     */
    public Resep(String nama, String bahan, String langkah) {
        this.nama = nama;
        this.bahan = bahan;
        this.langkah = langkah;
    }

    // =================================
    // 🧩 Getter dan Setter (Enkapsulasi)
    // =================================

    /** 
     * Mengambil nama resep 
     */
    public String getNama() { 
        return nama; 
    }

    /** 
     * Mengatur nama resep 
     */
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    /** 
     * Mengambil bahan resep 
     */
    public String getBahan() { 
        return bahan; 
    }

    /** 
     * Mengatur bahan resep 
     */
    public void setBahan(String bahan) { 
        this.bahan = bahan; 
    }

    /** 
     * Mengambil langkah-langkah resep 
     */
    public String getLangkah() { 
        return langkah; 
    }

    /** 
     * Mengatur langkah-langkah resep 
     */
    public void setLangkah(String langkah) { 
        this.langkah = langkah; 
    }

    // =================================
    // 🎭 Polimorfisme: Override toString()
    // =================================
    /**
     * Override method toString()
     * Digunakan agar saat objek Resep ditampilkan di JList,
     * yang muncul adalah nama resep, bukan alamat memori objek.
     */
    @Override
    public String toString() {
        return nama;
    }
}
