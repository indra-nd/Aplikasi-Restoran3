import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;


// KELAS ABSTRAK MenuItem
abstract class MenuItem {
    // Encapsulation: atribut dibuat private agar tidak bisa diakses langsung dari luar class
    private String nama;
    private double harga;
    private String kategori;

    // Constructor untuk mengisi data awal item menu
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter untuk mengambil nama item
    public String getNama() {
        return nama;
    }

    // Getter untuk mengambil harga item
    public double getHarga() {
        return harga;
    }

    // Getter untuk mengambil kategori item
    public String getKategori() {
        return kategori;
    }

    // Setter untuk mengubah nama item
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Setter untuk mengubah harga item
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Setter untuk mengubah kategori item
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Method abstrak yang wajib diimplementasikan oleh class turunan
    public abstract void tampilMenu();

    // Method abstrak untuk mengubah data object menjadi format teks agar dapat disimpan ke file
    public abstract String toFileFormat();
}

// Subclass dari MenuItem untuk merepresentasikan menu makanan.
class Makanan extends MenuItem {
    // Atribut tambahan khusus makanan
    private String jenisMakanan;

    // Constructor class Makanan
    public Makanan(String nama, double harga, String jenisMakanan) {
        // Memanggil constructor superclass MenuItems
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    // Getter jenis makanan
    public String getJenisMakanan() {
        return jenisMakanan;
    }

    // Setter jenis makanan
    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    // Implementasi method abstrak tampilMenu()
    // Polymorphism karena setiap subclass punya tampilan berbeda
    @Override
    public void tampilMenu() {
        System.out.println("[Makanan] " + getNama()
                + " | Rp" + getHarga()
                + " | Jenis: " + jenisMakanan);
    }

    // Mengubah object Makanan menjadi format teks untuk disimpan ke file
    @Override
    public String toFileFormat() {
        return "MAKANAN;" + getNama() + ";" + getHarga() + ";" + jenisMakanan;
    }
}

// Subclass dari MenuItem untuk merepresentasikan menu minuman.
class Minuman extends MenuItem {
    // Atribut tambahan khusus minuman
    private String jenisMinuman;

    // Constructor class Minuman
    public Minuman(String nama, double harga, String jenisMinuman) {
        // Memanggil constructor superclass MenuItem
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    // Getter jenis minuman
    public String getJenisMinuman() {
        return jenisMinuman;
    }

    // Setter jenis minuman
    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    // Implementasi method abstrak tampilMenu()
    @Override
    public void tampilMenu() {
        System.out.println("[Minuman] " + getNama()
                + " | Rp" + getHarga()
                + " | Jenis: " + jenisMinuman);
    }

    // Mengubah object Minuman menjadi format teks untuk disimpan ke file
    @Override
    public String toFileFormat() {
        return "MINUMAN;" + getNama() + ";" + getHarga() + ";" + jenisMinuman;
    }
}


// Subclass dari MenuItem untuk merepresentasikan diskon.
class Diskon extends MenuItem {
    // Atribut tambahan khusus diskon
    private double diskon;

    // Constructor class Diskon
    public Diskon(String nama, double diskon) {
        // Harga diskon dibuat 0 karena diskon bukan item yang dibayar
        super(nama, 0, "Diskon");
        this.diskon = diskon;
    }

    // Getter diskon
    public double getDiskon() {
        return diskon;
    }

    // Setter diskon
    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    // Implementasi method abstrak tampilMenu()
    @Override
    public void tampilMenu() {
        System.out.println("[Diskon] " + getNama()
                + " | Potongan: " + diskon + "%");
    }

    // Mengubah object Diskon menjadi format teks untuk disimpan ke file
    @Override
    public String toFileFormat() {
        return "DISKON;" + getNama() + ";0;" + diskon;
    }
}


// Exception khusus ketika item menu yang dipilih tidak ditemukan.
class MenuItemTidakDitemukanException extends Exception {
    public MenuItemTidakDitemukanException(String pesan) {
        super(pesan);
    }
}


// Class Menu untuk mengelola daftar semua menu restoran.
class Menu {
    // Object yang disimpan bisa berupa Makanan, Minuman, atau Diskon
    private ArrayList<MenuItem> daftarMenu;

    // Constructor class Menu
    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    // Method untuk menambahkan item baru ke daftar menu
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    // Getter daftar menu
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    // Method untuk menampilkan seluruh item menu
    public void tampilkanMenu() {
        // Mengecek apakah daftar menu masih kosong
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }

        System.out.println("\n===== DAFTAR MENU RESTORAN =====");

        // Perulangan untuk menampilkan semua menu
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");

            // Polymorphism: method tampilMenu() yang dipanggil tergantung object aslinya
            daftarMenu.get(i).tampilMenu();
        }
    }

    // Method untuk mengambil item berdasarkan index
    public MenuItem getItem(int index) throws MenuItemTidakDitemukanException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new MenuItemTidakDitemukanException("Item menu tidak ditemukan.");
        }
        return daftarMenu.get(index);
    }

    // Method untuk menyimpan daftar menu ke file teks
    public void simpanKeFile(String namaFile) {
        // try-with-resources digunakan agar file otomatis ditutup setelah selesai
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            // Menulis semua item menu ke file
            for (MenuItem item : daftarMenu) {
                writer.write(item.toFileFormat());
                writer.newLine();
            }
            System.out.println("Data menu berhasil disimpan ke file.");
        } catch (IOException e) {
            // Menangani error ketika proses penulisan file gagal
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // Method untuk memuat daftar menu dari file teks
    public void muatDariFile(String namaFile) {
        File file = new File(namaFile);

        // Mengecek apakah file menu sudah ada atau belum
        if (!file.exists()) {
            System.out.println("File menu belum ada. Program akan membuat data menu baru.");
            return;
        }

        // Menghapus data menu lama sebelum memuat data dari file
        daftarMenu.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;

            // Membaca file baris demi baris
            while ((baris = reader.readLine()) != null) {
                // Data dipisahkan menggunakan tanda titik koma (;)
                String[] data = baris.split(";");

                // Jika format data tidak lengkap, baris tersebut dilewati
                if (data.length < 4) {
                    continue;
                }

                String tipe = data[0];
                String nama = data[1];
                double harga = Double.parseDouble(data[2]);
                String infoTambahan = data[3];

                // Membuat object sesuai tipe data yang terbaca dari file
                switch (tipe.toUpperCase()) {
                    case "MAKANAN":
                        tambahItem(new Makanan(nama, harga, infoTambahan));
                        break;

                    case "MINUMAN":
                        tambahItem(new Minuman(nama, harga, infoTambahan));
                        break;

                    case "DISKON":
                        double persenDiskon = Double.parseDouble(infoTambahan);
                        tambahItem(new Diskon(nama, persenDiskon));
                        break;

                    default:
                        System.out.println("Tipe data tidak dikenal: " + tipe);
                }
            }

            System.out.println("Data menu berhasil dimuat dari file.");
        } catch (IOException | NumberFormatException e) {
            // Menangani error file atau error konversi angka
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}


// Class Pesanan untuk mencatat item-item yang dipesan pelanggan.
class Pesanan {
    // ArrayList untuk menyimpan daftar item pesanan
    private ArrayList<MenuItem> itemPesanan;

    // Constructor class Pesanan
    public Pesanan() {
        itemPesanan = new ArrayList<>();
    }

    // Method untuk menambahkan item ke dalam pesanan
    public void tambahPesanan(MenuItem item) {
        itemPesanan.add(item);
    }

    // Getter daftar pesanan
    public ArrayList<MenuItem> getItemPesanan() {
        return itemPesanan;
    }

    // Method untuk menghitung subtotal pesanan sebelum diskon
    public double hitungSubtotal() {
        double subtotal = 0;

        // Menjumlahkan harga semua item selain Diskon
        for (MenuItem item : itemPesanan) {
            if (!(item instanceof Diskon)) {
                subtotal += item.getHarga();
            }
        }

        return subtotal;
    }

    // Method untuk menghitung total diskon dari pesanan
    public double hitungTotalDiskon() {
        double subtotal = hitungSubtotal();
        double totalDiskon = 0;

        // Mengecek setiap item apakah merupakan object Diskon
        for (MenuItem item : itemPesanan) {
            if (item instanceof Diskon) {
                // Casting dari MenuItem menjadi Diskon agar bisa mengakses getDiskon()
                Diskon d = (Diskon) item;
                totalDiskon += subtotal * d.getDiskon() / 100;
            }
        }

        return totalDiskon;
    }

    // Method untuk menghitung total bayar setelah diskon
    public double hitungTotalBayar() {
        double total = hitungSubtotal() - hitungTotalDiskon();

        // Jika diskon lebih besar dari subtotal, total tidak boleh negatif
        if (total < 0) {
            total = 0;
        }

        return total;
    }

    // Method untuk menampilkan struk ke layar
    public void tampilkanStruk() {
        System.out.println(buatStruk());
    }

    // Method untuk membuat isi struk dalam bentuk String
    public String buatStruk() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n========== STRUK PESANAN ==========\n");

        // Mengecek apakah pesanan masih kosong
        if (itemPesanan.isEmpty()) {
            sb.append("Belum ada pesanan.\n");
        } else {
            // Menampilkan semua item pesanan
            for (int i = 0; i < itemPesanan.size(); i++) {
                MenuItem item = itemPesanan.get(i);

                sb.append(i + 1).append(". ");

                // Jika item adalah diskon, tampilkan format diskon
                if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    sb.append(item.getNama())
                            .append(" | Diskon ")
                            .append(d.getDiskon())
                            .append("%\n");
                } else {
                    // Jika item makanan/minuman, tampilkan nama, kategori, dan harga
                    sb.append(item.getNama())
                            .append(" | ")
                            .append(item.getKategori())
                            .append(" | Rp")
                            .append(item.getHarga())
                            .append("\n");
                }
            }
        }

        sb.append("-----------------------------------\n");
        sb.append("Subtotal     : Rp").append(hitungSubtotal()).append("\n");
        sb.append("Total Diskon : Rp").append(hitungTotalDiskon()).append("\n");
        sb.append("Total Bayar  : Rp").append(hitungTotalBayar()).append("\n");
        sb.append("===================================\n");

        return sb.toString();
    }

    // Method untuk menyimpan struk ke file teks
    public void simpanStrukKeFile(String namaFile) {
        // true pada FileWriter berarti data baru ditambahkan, bukan menimpa data lama
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile, true))) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            // Menulis tanggal dan waktu transaksi
            writer.write("Tanggal: " + LocalDateTime.now().format(formatter));
            writer.newLine();

            // Menulis isi struk
            writer.write(buatStruk());
            writer.newLine();
            writer.write("==============================================");
            writer.newLine();

            System.out.println("Struk berhasil disimpan ke file: " + namaFile);
        } catch (IOException e) {
            // Menangani error ketika gagal menyimpan struk
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }

    // Method static untuk membaca isi file struk tanpa harus membuat object Pesanan
    public static void muatStrukDariFile(String namaFile) {
        File file = new File(namaFile);

        // Mengecek apakah file struk tersedia
        if (!file.exists()) {
            System.out.println("File struk belum ada.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;

            System.out.println("\n===== DATA STRUK DARI FILE =====");

            // Membaca dan menampilkan isi file struk baris demi baris
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            // Menangani error ketika gagal membaca file struk
            System.out.println("Gagal membaca struk: " + e.getMessage());
        }
    }
}


// Berisi method main sebagai titik awal program dijalankan.
public class Main {
    // Scanner digunakan untuk menerima input dari pengguna
    private static Scanner input = new Scanner(System.in);

    // Konstanta nama file untuk penyimpanan data menu dan struk
    private static final String FILE_MENU = "menu.txt";
    private static final String FILE_STRUK = "struk.txt";

    public static void main(String[] args) {
        // Membuat object Menu dan Pesanan
        Menu menuRestoran = new Menu();
        Pesanan pesanan = new Pesanan();

        // Memuat data menu dari file saat program pertama kali dijalankan
        menuRestoran.muatDariFile(FILE_MENU);

        boolean jalan = true;

        // Perulangan utama program
        while (jalan) {
            System.out.println("\n========== APLIKASI MANAJEMEN RESTORAN ==========");
            System.out.println("1. Tambahkan item baru ke menu");
            System.out.println("2. Tampilkan menu restoran");
            System.out.println("3. Terima pesanan pelanggan");
            System.out.println("4. Hitung total biaya pesanan");
            System.out.println("5. Tampilkan dan simpan struk pesanan");
            System.out.println("6. Muat / tampilkan struk dari file");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = bacaInteger();

            // Struktur keputusan untuk memproses pilihan user
            switch (pilihan) {
                case 1:
                    tambahItemMenu(menuRestoran);

                    // Setelah menambah menu, data langsung disimpan ke file
                    menuRestoran.simpanKeFile(FILE_MENU);
                    break;

                case 2:
                    menuRestoran.tampilkanMenu();
                    break;

                case 3:
                    terimaPesanan(menuRestoran, pesanan);
                    break;

                case 4:
                    System.out.println("Subtotal     : Rp" + pesanan.hitungSubtotal());
                    System.out.println("Total Diskon : Rp" + pesanan.hitungTotalDiskon());
                    System.out.println("Total Bayar  : Rp" + pesanan.hitungTotalBayar());
                    break;

                case 5:
                    pesanan.tampilkanStruk();
                    pesanan.simpanStrukKeFile(FILE_STRUK);
                    break;

                case 6:
                    Pesanan.muatStrukDariFile(FILE_STRUK);
                    break;

                case 7:
                    // Sebelum keluar, data menu disimpan kembali ke file
                    menuRestoran.simpanKeFile(FILE_MENU);
                    System.out.println("Terima kasih. Program selesai.");
                    jalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method untuk menambahkan item baru ke menu restoran
    private static void tambahItemMenu(Menu menuRestoran) {
        System.out.println("\n===== TAMBAH ITEM MENU =====");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih jenis item: ");

        int pilihan = bacaInteger();

        // Membersihkan newline setelah input angka
        input.nextLine();

        System.out.print("Nama item: ");
        String nama = input.nextLine();

        // Menentukan jenis item yang akan dibuat
        switch (pilihan) {
            case 1:
                System.out.print("Harga makanan: ");
                double hargaMakanan = bacaDouble();

                input.nextLine();

                System.out.print("Jenis makanan: ");
                String jenisMakanan = input.nextLine();

                // Membuat object Makanan dan memasukkannya ke menu
                menuRestoran.tambahItem(new Makanan(nama, hargaMakanan, jenisMakanan));
                System.out.println("Makanan berhasil ditambahkan.");
                break;

            case 2:
                System.out.print("Harga minuman: ");
                double hargaMinuman = bacaDouble();

                input.nextLine();

                System.out.print("Jenis minuman: ");
                String jenisMinuman = input.nextLine();

                // Membuat object Minuman dan memasukkannya ke menu
                menuRestoran.tambahItem(new Minuman(nama, hargaMinuman, jenisMinuman));
                System.out.println("Minuman berhasil ditambahkan.");
                break;

            case 3:
                System.out.print("Persentase diskon: ");
                double persenDiskon = bacaDouble();

                // Membuat object Diskon dan memasukkannya ke menu
                menuRestoran.tambahItem(new Diskon(nama, persenDiskon));
                System.out.println("Diskon berhasil ditambahkan.");
                break;

            default:
                System.out.println("Jenis item tidak valid.");
        }
    }

    // Method untuk menerima pesanan dari pelanggan
    private static void terimaPesanan(Menu menuRestoran, Pesanan pesanan) {
        // Jika daftar menu kosong, pesanan tidak bisa dilakukan
        if (menuRestoran.getDaftarMenu().isEmpty()) {
            System.out.println("Menu masih kosong. Tambahkan menu terlebih dahulu.");
            return;
        }

        boolean lanjutPesan = true;

        // Perulangan agar pelanggan bisa memesan lebih dari satu item
        while (lanjutPesan) {
            menuRestoran.tampilkanMenu();

            System.out.print("Masukkan nomor menu yang dipesan: ");
            int nomor = bacaInteger();

            try {
                // Mengambil item berdasarkan nomor menu
                MenuItem item = menuRestoran.getItem(nomor - 1);

                // Menambahkan item ke pesanan
                pesanan.tambahPesanan(item);

                System.out.println(item.getNama() + " berhasil ditambahkan ke pesanan.");
            } catch (MenuItemTidakDitemukanException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("Tambah pesanan lagi? (y/n): ");
            String jawab = input.next();

            if (!jawab.equalsIgnoreCase("y")) {
                lanjutPesan = false;
            }
        }
    }

    // Method untuk membaca input integer dengan validasi
    private static int bacaInteger() {
        // Input harus berupa integer
        while (!input.hasNextInt()) {
            System.out.print("Input harus berupa angka. Masukkan ulang: ");
            input.next();
        }
        return input.nextInt();
    }

    // Method untuk membaca input double dengan validasi
    private static double bacaDouble() {
        // Input harus berupa double
        while (!input.hasNextDouble()) {
            System.out.print("Input harus berupa angka. Masukkan ulang: ");
            input.next();
        }
        return input.nextDouble();
    }
}