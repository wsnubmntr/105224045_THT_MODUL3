import java.util.Scanner;

public class THT3_105224045 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Inisialisasi stok sesuai soal [cite: 251, 252, 253]
        int stokVIP = 5;
        int stokFestival = 25;
        int stokTribune = 35;
        
        boolean mesinMenyala = true;

        // Mesin selalu nyala (Looping Utama) [cite: 254, 255]
        while (mesinMenyala) {
            System.out.println("\n=== Universitas Pertamina SoundFest 2026 ===");
            System.out.println("Sisa Stok Tiket:");
            System.out.println("1. VIP (Rp 1.500.000) - Stok: " + stokVIP);
            System.out.println("2. Festival (Rp 800.000) - Stok: " + stokFestival);
            System.out.println("3. Tribune (Rp 500.000) - Stok: " + stokTribune);
            System.out.println("4. Matikan Mesin (Teknisi)");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();

            // Menu nomor 4 untuk mematikan mesin [cite: 256]
            if (pilihan == 4) {
                System.out.println("Mesin dimatikan...");
                mesinMenyala = false;
                break; 
            }

            // Variabel untuk transaksi ini
            int hargaTiket = 0;
            int stokSekarang = 0;
            int syaratUsia = 0;
            String kategori = "";

            // Menentukan kategori tiket [cite: 251, 252, 253]
            switch (pilihan) {
                case 1:
                    kategori = "VIP";
                    hargaTiket = 1500000;
                    stokSekarang = stokVIP;
                    syaratUsia = 18;
                    break;
                case 2:
                    kategori = "Festival";
                    hargaTiket = 800000;
                    stokSekarang = stokFestival;
                    syaratUsia = 15;
                    break;
                case 3:
                    kategori = "Tribune";
                    hargaTiket = 500000;
                    stokSekarang = stokTribune;
                    syaratUsia = 0; // Tidak ada batasan
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
                    continue; // Kembali ke menu utama [cite: 240]
            }

            System.out.print("Jumlah tiket yang ingin dibeli: ");
            int jumlahBeli = input.nextInt();

            // Cek persediaan sebelum tanya usia [cite: 257, 258]
            if (jumlahBeli > stokSekarang) {
                System.out.println("Maaf, stok tidak mencukupi. Stok " + kategori + " sisa " + stokSekarang);
                continue; 
            }

            int tiketBerhasil = 0;
            boolean batalDarurat = false;

            // Proses input usia tiket satu per satu [cite: 259, 260]
            for (int i = 1; i <= jumlahBeli; i++) {
                int usia;
                
                // Loop validasi usia tidak logis 
                while (true) {
                    System.out.print("Masukkan usia untuk Tiket ke-" + i + " (ketik -1 untuk batal): ");
                    usia = input.nextInt();

                    if (usia == -1) {
                        batalDarurat = true;
                        break; // Keluar dari loop input usia [cite: 231]
                    }

                    if (usia <= 0 || usia > 120) {
                        System.out.println("Usia tidak logis. Silakan masukkan kembali.");
                    } else {
                        break; // Usia masuk akal, lanjut ke verifikasi syarat
                    }
                }

                if (batalDarurat) {
                    System.out.println("Transaksi dibatalkan oleh pengguna.");
                    break; // Keluar dari loop jumlah tiket [cite: 270]
                }

                // Verifikasi syarat usia per tiket [cite: 264, 267]
                if (usia >= syaratUsia) {
                    System.out.println("Tiket ke-" + i + " Berhasil diverifikasi.");
                    tiketBerhasil++;
                } else {
                    System.out.println("Tiket ke-" + i + " Gagal: Usia minimal " + syaratUsia + " tahun.");
                }
            }

            // Kalo tidak batal darurat, cetak nota dan update stok [cite: 280, 281]
            if (!batalDarurat) {
                long totalHarga = (long) tiketBerhasil * hargaTiket;
                System.out.println("\n--- NOTA PEMBAYARAN ---");
                System.out.println("Kategori: " + kategori);
                System.out.println("Tiket Berhasil: " + tiketBerhasil);
                System.out.println("Total Tagihan: Rp " + totalHarga);
                
                if (pilihan == 1) stokVIP -= tiketBerhasil;
                else if (pilihan == 2) stokFestival -= tiketBerhasil;
                else if (pilihan == 3) stokTribune -= tiketBerhasil;
            }
        }
        input.close();
    }
}