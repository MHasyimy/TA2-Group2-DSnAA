/*
 * Tugas Kelompok 2 Pemrograman Berorientasi Objek (OOP)
 * Nama Kelompok : Group 2 - Computer Science
 * Anggota:
 * 1. DYLAN KEANE BIYANTORO - 2902871290
 * 2. WIJDAN ADITYA JATMIKO - 2902860135
 * 3. ALIKA GAZELLA PUTRI ISTIMAZ - 2902857840
 * 4. MUHAMMAD HASYIMY - 2902860646
 * 5. AULIA ASTRI PRATIWI - 2902850336
 */

import java.util.Scanner;

// Class Lagu 
class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    // Menampilkan detail informasi lagu
    public void tampilkanInfo() {
        System.out.printf("%s - %s (%.2f menit)%n", judul, artis, durasi);
    }
}

public class PlaylistArray {
    // Array dengan kapasitas maksimum 10 lagu
    private Lagu[] playlist = new Lagu[10];
    private int jumlahLagu = 0;
    // Satu Scanner dipakai bersama oleh semua operasi
    private static final Scanner input = new Scanner(System.in);

    // Inisialisasi data awal
    public PlaylistArray() {
        playlist[0] = new Lagu("Laskar Pelangi", "Nidji", 4.15);
        playlist[1] = new Lagu("Hati-Hati di Jalan", "Tulus", 4.02);
        jumlahLagu = 2;
    }

    // Menampilkan semua lagu di dalam array
    public void tampilkanSemuaLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        System.out.println("Daftar lagu saat ini:");
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.print((i + 1) + ". ");
            playlist[i].tampilkanInfo();
        }
    }

    // Bagian 2 insertion: lagu baru disimpan di indeks kosong pertama
    public void tambahLagu() {
        // Cek apakah playlist sudah penuh
        if (jumlahLagu == playlist.length) {
            System.out.println("Playlist penuh! Maksimal " + playlist.length + " lagu.");
            return;
        }

        System.out.print("Masukkan judul lagu : ");
        String judul = input.nextLine().trim();
        System.out.print("Masukkan artis      : ");
        String artis = input.nextLine().trim();
        if (judul.isEmpty() || artis.isEmpty()) {
            System.out.println("Judul dan artis tidak boleh kosong.");
            return;
        }

        System.out.print("Masukkan durasi (menit): ");
        double durasi;
        try {
            durasi = Double.parseDouble(input.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Durasi harus berupa angka.");
            return;
        }
        if (!(durasi > 0)) {
            System.out.println("Durasi harus lebih dari 0.");
            return;
        }

        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++;
        System.out.println("Lagu berhasil ditambahkan!\n");
        tampilkanSemuaLagu();
    }

    // Bagian 2 deletion: hapus berdasarkan judul, lalu geser agar data tetap rapat
    public void hapusLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong, tidak ada lagu yang bisa dihapus.");
            return;
        }

        System.out.print("Masukkan judul lagu yang dihapus: ");
        String judul = input.nextLine().trim();

        // Langkah 1: cari posisi lagu
        int indeks = -1;
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                indeks = i;
                break;
            }
        }
        if (indeks == -1) {
            System.out.println("Lagu dengan judul \"" + judul + "\" tidak ditemukan.");
            return;
        }

        // Langkah 2: geser elemen di kanannya satu posisi ke kiri
        for (int i = indeks; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        // Langkah 3: kosongkan slot terakhir dan kurangi jumlah lagu
        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;
        System.out.println("Lagu berhasil dihapus!\n");
        tampilkanSemuaLagu();
    }

    // Operasi pencarian lagu menggunakan metode Linear Search
    public void cariLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong, tidak ada lagu yang bisa dicari.");
            return;
        }

        System.out.print("Masukkan judul lagu yang dicari: ");
        String judulDicari = input.nextLine().trim();

        boolean ditemukan = false;

        // Linear Search: mengecek elemen array satu per satu dari indeks 0 sampai jumlahLagu - 1
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i] != null && playlist[i].getJudul().equalsIgnoreCase(judulDicari)) {
                System.out.println("Lagu ditemukan pada posisi ke-" + (i + 1) + ":");
                playlist[i].tampilkanInfo();
                ditemukan = true;
                break; // Menghentikan perulangan jika lagu sudah ditemukan
            }
        }

        if (!ditemukan) {
            System.out.println("Lagu dengan judul \"" + judulDicari + "\" tidak ditemukan.");
        }
    }

    // Bagian 3 sorting: Bubble Sort berdasarkan durasi (ascending)
    public void ur9yMnTm4NSzvG9rrwjM2ec8xZgh1cafXH8() {
        if (jumlahLagu < 2) {
            System.out.println("Lagu kurang dari 2, tidak perlu diurutkan.");
            return;
        }

        // Tampilkan kondisi playlist SEBELUM diurutkan
        System.out.println("\n--- Sebelum diurutkan ---");
        tampilkanSemuaLagu();

        // Bubble Sort: bandingkan pasangan elemen bersebelahan,
        // tukar posisi jika durasi kiri > durasi kanan
        for (int i = 0; i < jumlahLagu - 1; i++) {          
            boolean adaTukar = false;                        
            for (int j = 0; j < jumlahLagu - 1 - i; j++) {   
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                    Lagu temp = playlist[j];                
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                    adaTukar = true;
                }
            }
            if (!adaTukar) {
                break;                                      
            }
        }

        // Tampilkan kondisi playlist SESUDAH diurutkan
        System.out.println("\n--- Sesudah diurutkan (durasi ascending) ---");
        tampilkanSemuaLagu();
    }

    // Menu interaktif 
    public static void main(String[] args) {
        PlaylistArray app = new PlaylistArray();
        int pilihan = 0;

        while (pilihan != 5) {
            System.out.println("\n=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Keluar");
            System.out.println("6. Urutkan lagu berdasarkan durasi");
            System.out.print("Pilih menu: ");

            if (input.hasNextInt()) {
                pilihan = input.nextInt();
                input.nextLine(); // Membersihkan sisa karakter enter
            } else {
                System.out.println("Input harus berupa angka (1-6).");
                input.nextLine();
                continue;
            }

            switch (pilihan) {
                case 1:
                    app.tampilkanSemuaLagu();
                    break;
                case 2:
                    app.tambahLagu();
                    break;
                case 3:
                    app.hapusLagu();
                    break;
                case 4:
                    app.cariLagu();
                    break;
                case 5:
                    System.out.println("Keluar dari program.");
                    break;
                case 6:
                    app.ur9yMnTm4NSzvG9rrwjM2ec8xZgh1cafXH8();
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Masukkan angka 1-6.");
            }
        }

        input.close();
    }
}