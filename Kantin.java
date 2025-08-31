import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kantin{

    // ================= CLASS MAKANAN =================
    public static class Makanan {
        private static int makananCounter = 0;
        private int id;
        private String nama;
        private String jenis;
        private int harga;

        public Makanan(String nama, String jenis, int harga) {
            makananCounter++;
            this.id = makananCounter;
            this.nama = nama;
            this.jenis = jenis;
            this.harga = harga;
        }

        public int getId() {
            return id;
        }

        public String getNama() {
            return nama;
        }

        public String getJenis() {
            return jenis;
        }

        public int getHarga() {
            return harga;
        }

        public String tampilkanInfo() {
            return id + ". " + nama + " (" + jenis + ") - Rp " + harga;
        }
    }

    // ================= CLASS KIOS =================
    public static class Kios {
        private static int kiosCounter = 0;
        private int id;
        private String nama;
        private List<Makanan> daftarMakanan;

        public Kios(String nama) {
            kiosCounter++;
            this.id = kiosCounter;
            this.nama = nama;
            this.daftarMakanan = new ArrayList<>();
        }

        public int getId() {
            return id;
        }

        public String getNama() {
            return nama;
        }

        public void tambahMakanan(Makanan makanan) {
            daftarMakanan.add(makanan);
        }

        public void tampilkanMenu() {
        System.out.println("\n=== Menu " + nama + " ===");
        for (Makanan m : daftarMakanan) {
            System.out.println(m.tampilkanInfo());
        }
    }

        public List<Makanan> getDaftarMakanan() {
            return daftarMakanan;
        }

        public String tampilkanInfo() {
            return "Kios " + id + ": " + nama;
        }
    }

    // ================= CLASS PESANAN =================
    public static class listPesanan {
        private static int pesananCounter = 0;
        private int id;
        private List<Makanan> daftarPesanan;
        private int totalHarga;

        public listPesanan() {
            pesananCounter++;
            this.id = pesananCounter;
            this.daftarPesanan = new ArrayList<>();
            this.totalHarga = 0;
        }

        public int getId() {
            return id;
        }

        public void tambahPesanan(Makanan makanan) {
            daftarPesanan.add(makanan);
            totalHarga += makanan.getHarga();
        }

        public List<Makanan> getDaftarPesanan() {
            return daftarPesanan;
        }

        public int getTotalHarga() {
            return totalHarga;
        }

        public String tampilkanPesanan() {
            StringBuilder sb = new StringBuilder();
            sb.append("Pesanan ID: ").append(id).append("\n");
            for (Makanan m : daftarPesanan) {
                sb.append("- ").append(m.getNama())
                  .append(" Rp").append(m.getHarga()).append("\n");
            }
            sb.append("Total: Rp").append(totalHarga).append("\n");
            return sb.toString();
        }
    }

    // ================= MAIN CLASS =================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Kios kios1 = new Kios("Kantin A");
        kios1.tambahMakanan(new Makanan("Nasi Goreng", "Makanan", 15000));
        kios1.tambahMakanan(new Makanan("Es Teh", "Minuman", 5000));
        kios1.tambahMakanan(new Makanan("Roti Bakar", "Makanan", 20000));

        listPesanan pesanan = new listPesanan();

        int pilihan;
        do {
            System.out.println("\n=== MENU KANTIN ===");
            System.out.println("1. Lihat Menu Makanan");
            System.out.println("2. Tambah Pesanan");
            System.out.println("3. Lihat Pesanan");
            System.out.println("4. Pembayaran");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    kios1.tampilkanMenu();
                    break;
                case 2:
                    kios1.tampilkanMenu();
                    System.out.print("Masukkan ID makanan yang ingin dipesan: ");
                    int idMakanan = sc.nextInt();
                    boolean ketemu = false;
                    for (Makanan m : kios1.getDaftarMakanan()) {
                        if (m.getId() == idMakanan) {
                            pesanan.tambahPesanan(m);
                            System.out.println(m.getNama() + " berhasil ditambahkan ke pesanan.");
                            ketemu = true;
                            break;
                        }
                    }
                    if (!ketemu) {
                        System.out.println("Makanan dengan ID tersebut tidak ada.");
                    }
                    break;
                case 3:
                    System.out.println(pesanan.tampilkanPesanan());
                    break;
                case 4:
                    if (pesanan.getDaftarPesanan().isEmpty()) {
                        System.out.println("Belum ada pesanan, silakan pesan dulu.");
                    } else {
                        pesanan.tampilkanPesanan();
                        System.out.println("Total harga pesanan: Rp " + pesanan.getTotalHarga());
                        System.out.print("Masukkan jumlah uang: Rp ");
                        int bayar = sc.nextInt();
                        if (bayar >= pesanan.getTotalHarga()) {
                            int kembalian = bayar - pesanan.getTotalHarga();
                            System.out.println("Pembayaran berhasil!");
                            System.out.println("Kembalian : Rp " + kembalian);
                            System.out.println("Terimakasih!");
                            pesanan = new listPesanan();
                        } else {
                            System.out.println("Uang tidak cukup!");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih sudah berbelanja disini!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}

