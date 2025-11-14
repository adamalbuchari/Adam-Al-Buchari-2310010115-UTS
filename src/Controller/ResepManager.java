package controller;

import java.io.*;
import java.util.ArrayList;
import model.Resep;

public class ResepManager {
    private ArrayList<Resep> daftarResep = new ArrayList<>();

    public void tambahResep(Resep r) {
        daftarResep.add(r);
    }

    public void hapusResep(int index) {
        if(index >= 0 && index < daftarResep.size()) {
            daftarResep.remove(index);
        }
    }

    public void ubahResep(int index, Resep r) {
        if(index >= 0 && index < daftarResep.size()) {
            daftarResep.set(index, r);
        }
    }

    public ArrayList<Resep> getDaftarResep() {
        return daftarResep;
    }

    // ✅ Simpan daftar resep ke file
    public void simpanData(String namaFile) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(namaFile))) {
            oos.writeObject(daftarResep);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // ✅ Muat daftar resep dari file
    public void muatData(String namaFile) {
        File f = new File(namaFile);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(namaFile))) {
            daftarResep = (ArrayList<Resep>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Gagal memuat data: " + e.getMessage());
        }
    }
}
