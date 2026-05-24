import java.util.Scanner;

public class Main {
    static Menu[] daftarMenu = new Menu[100];
    static int jumlahMenu = 0;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiMenuAwal(); 

        boolean jalan = true;
        // IMPLEMENTASI PERULANGAN (while) UNTUK MENU UTAMA APLIKASI
        while (jalan) {
            System.out.println("\n=======================================");
            System.out.println("      SISTEM RESTORAN SEDERHANA      ");
            System.out.println("=======================================");
            System.out.println("1. Menu Pelanggan (Pesan Makanan)");
            System.out.println("2. Menu Pengelola (Manajemen Menu)");
            System.out.println("3. Keluar Aplikasi");
            System.out.print("Pilih menu navigasi (1-3): ");
            
            String pilihan = scanner.nextLine();

            // IMPLEMENTASI PERCABANGAN (switch-case)
            switch (pilihan) {
                case "1":
                    menuPelanggan();
                    break;
                case "2":
                    menuPengelola();
                    break;
                case "3":
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;
                default:
                    System.out.println("Input tidak valid! Silakan masukkan angka 1, 2, atau 3.");
            }
        }
    }

static void inisialisasiMenuAwal() {
    tambahMenuKeArray(new Menu("Nasi Goreng Spesial", 25000, "Makanan"));
    tambahMenuKeArray(new Menu("Ayam Bakar Madu", 30000, "Makanan"));
    tambahMenuKeArray(new Menu("Mie Goreng Seafood", 28000, "Makanan"));
    tambahMenuKeArray(new Menu("Sate Ayam (10 Tusuk)", 20000, "Makanan"));
    
    tambahMenuKeArray(new Menu("Es Teh Manis", 5000, "Minuman"));
    tambahMenuKeArray(new Menu("Es Jeruk Peras", 8000, "Minuman"));
    tambahMenuKeArray(new Menu("Kopi Hitam", 10000, "Minuman"));
    tambahMenuKeArray(new Menu("Jus Alpukat", 15000, "Minuman"));
}

static void tambahMenuKeArray(Menu menu) {
    if (jumlahMenu < daftarMenu.length) {
        daftarMenu[jumlahMenu] = menu;
        jumlahMenu++;
    }
}

static void menuPelanggan() {
    Menu[] pesanan = new Menu[100];
    int[] qtyPesanan = new int[100];
    int jumlahPesanan = 0;

    System.out.println("\n--- SILAKAN MEMESAN ---");
    tampilkanDaftarMenu();

    // IMPLEMENTASI PERULANGAN PEMESANAN (Validasi input berulang jika salah)
    while (true) {
        System.out.print("\nMasukkan Nomor Menu yang ingin dipesan (atau ketik 'selesai'): ");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("selesai")) {
            break; // Keluar dari perulangan jika input 'selesai'
        }

        try {
            int nomor = Integer.parseInt(input);
            
            // IMPLEMENTASI PERCABANGAN (if-else) Validasi Input Nomor Menu
            if (nomor < 1 || nomor > jumlahMenu) {
                System.out.println("Peringatan: Nomor menu tidak tersedia. Silakan coba lagi.");
                continue;
            }

            System.out.print("Masukkan jumlah porsi: ");
            int qty = Integer.parseInt(scanner.nextLine());
            
            if (qty <= 0) {
                System.out.println("Peringatan: Jumlah porsi harus lebih dari 0.");
                continue;
            }

            pesanan[jumlahPesanan] = daftarMenu[nomor - 1];
            qtyPesanan[jumlahPesanan] = qty;
            jumlahPesanan++;
            System.out.println("Berhasil menambahkan " + daftarMenu[nomor - 1].nama + " ke keranjang.");

        } catch (NumberFormatException e) {
            System.out.println("Peringatan: Input harus berupa Angka atau teks 'selesai'.");
        }
    }

    if (jumlahPesanan > 0) {
        cetakStruk(pesanan, qtyPesanan, jumlahPesanan);
    } else {
        System.out.println("Anda belum memesan apa pun.");
    }
}

static void tampilkanDaftarMenu() {
    System.out.println("\nKATEGORI: MAKANAN");
    // IMPLEMENTASI PERULANGAN (for)
    for (int i = 0; i < jumlahMenu; i++) {
        if (daftarMenu[i].kategori.equalsIgnoreCase("Makanan")) {
            System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
        }
    }

    System.out.println("\nKATEGORI: MINUMAN");
    for (int i = 0; i < jumlahMenu; i++) {
        if (daftarMenu[i].kategori.equalsIgnoreCase("Minuman")) {
            System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
        }
    }
}

static void cetakStruk(Menu[] pesanan, int[] qtyPesanan, int jumlahPesanan) {
    double subtotal = 0;
    boolean pesanMinuman = false;
    String minumanPromo = "";

    System.out.println("\n=======================================");
    System.out.println("             STRUK PESANAN             ");
    System.out.println("=======================================");
    
    // Menghitung subtotal belanjaan
    for (int i = 0; i < jumlahPesanan; i++) {
        double totalItem = pesanan[i].harga * qtyPesanan[i];
        subtotal += totalItem;
        System.out.println(pesanan[i].nama + " (x" + qtyPesanan[i] + ")");
        System.out.println("   Rp " + pesanan[i].harga + " = Rp " + totalItem);
        
        // Logika untuk mencatat minuman pertama yang dipesan demi promo BOGO
        if (pesanan[i].kategori.equalsIgnoreCase("Minuman") && !pesanMinuman) {
            pesanMinuman = true;
            minumanPromo = pesanan[i].nama;
        }
    }

    double pajak = subtotal * 0.10;
    double biayaPelayanan = 20000;
    double totalSementara = subtotal + pajak + biayaPelayanan;
    
    System.out.println("---------------------------------------");
    System.out.println("Subtotal        : Rp " + subtotal);
    System.out.println("Pajak (10%)     : Rp " + pajak);
    System.out.println("Biaya Pelayanan : Rp " + biayaPelayanan);
    System.out.println("---------------------------------------");
    System.out.println("Total Biaya     : Rp " + totalSementara);

    // IMPLEMENTASI PERCABANGAN MULTIPLE / NESTED (Aturan Diskon & Promo)
    double diskon = 0;
    if (totalSementara > 100000) {
        diskon = totalSementara * 0.10;
        System.out.println("Diskon 10%      : -Rp " + diskon + " (Karena total > Rp 100.000)");
    }

    if (totalSementara > 50000 && pesanMinuman) {
        System.out.println("PROMO BOGO      : GRATIS 1 " + minumanPromo + " (Karena total > Rp 50.000)");
    }

    double totalAkhir = totalSementara - diskon;
    System.out.println("=======================================");
    System.out.println("TOTAL BAYAR     : Rp " + totalAkhir);
    System.out.println("=======================================\n");
}


static void menuPengelola() {
    boolean diPengelola = true;
    // IMPLEMENTASI PERULANGAN (do-while)
    do {
        System.out.println("\n--- MENU PENGELOLA ---");
        System.out.println("1. Tambah Menu Baru");
        System.out.println("2. Ubah Harga Menu");
        System.out.println("3. Hapus Menu");
        System.out.println("4. Kembali ke Menu Utama");
        System.out.print("Pilih opsi (1-4): ");
        String opsi = scanner.nextLine();

        switch (opsi) {
            case "1":
                tambahMenu();
                break;
            case "2":
                ubahHargaMenu();
                break;
            case "3":
                hapusMenu();
                break;
            case "4":
                diPengelola = false; // Keluar loop do-while, kembali ke parent menu
                break;
            default:
                System.out.println("Opsi tidak valid. Silakan coba kembali.");
        }
    } while (diPengelola);
}

static void tambahMenu() {
    while (true) {
        System.out.print("\nMasukkan Nama Menu Baru (atau 'selesai' untuk kembali): ");
        String nama = scanner.nextLine();
        if (nama.equalsIgnoreCase("selesai")) break;

        System.out.print("Masukkan Harga: Rp ");
        double harga = Double.parseDouble(scanner.nextLine());

        System.out.print("Masukkan Kategori (Makanan/Minuman): ");
        String kategori = scanner.nextLine();

        tambahMenuKeArray(new Menu(nama, harga, kategori));
        System.out.println("Menu '" + nama + "' berhasil ditambahkan!");
    }
}

static void ubahHargaMenu() {
    tampilkanDaftarMenu();
    System.out.print("\nMasukkan Nomor Menu yang ingin diubah harganya: ");
    int index = Integer.parseInt(scanner.nextLine()) - 1;

    if (index >= 0 && index < jumlahMenu) {
        System.out.print("Masukkan Harga Baru: Rp ");
        double hargaBaru = Double.parseDouble(scanner.nextLine());

        System.out.print("Apakah Anda yakin ingin mengubah harga " + daftarMenu[index].nama + "? (Ya/Tidak): ");
        String konfirmasi = scanner.nextLine();

        // IMPLEMENTASI STRING METHOD (equalsIgnoreCase)
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu[index].harga = hargaBaru;
            System.out.println("Harga berhasil diperbarui!");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    } else {
        System.out.println("Nomor menu tidak ditemukan!");
    }
}

static void hapusMenu() {
    tampilkanDaftarMenu();
    System.out.print("\nMasukkan Nomor Menu yang ingin dihapus: ");
    int index = Integer.parseInt(scanner.nextLine()) - 1;

    if (index >= 0 && index < jumlahMenu) {
        System.out.print("Apakah Anda yakin ingin menghapus " + daftarMenu[index].nama + " dari daftar? (Ya/Tidak): ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            // Logika manipulasi Array: menggeser elemen pasca penghapusan
            for (int i = index; i < jumlahMenu - 1; i++) {
                daftarMenu[i] = daftarMenu[i + 1];
            }
            daftarMenu[jumlahMenu - 1] = null; // Membersihkan sisa duplikasi di indeks terakhir
            jumlahMenu--;
            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    } else {
        System.out.println("Nomor menu tidak ditemukan!");
    }
}
}
