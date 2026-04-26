import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Buku list = new Buku();

        list.tambahBuku("BK101", "Resep Masak", "Tono", false);
        list.tambahBuku("BK102", "Ngoding Asik", "Budi", false);
        list.tambahBuku("BK103", "Naik Gunung", "Sutrisno", false);

        int pilihan;
        char lanjut;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    do {
                        if (list.count() < 5) {
                            System.out.println("\nJumlah buku masih kurang dari 5, silakan tambahkan data");
                        }

                        System.out.print("Masukkan Kode Buku: ");
                        String kode = input.nextLine();

                        if (kode.length() > 5) {
                            System.out.println("Kode buku maksimal 5 karakter!");
                            continue;
                        }

                        System.out.print("Masukkan Judul: ");
                        String judul = input.nextLine();

                        System.out.print("Masukkan Penulis: ");
                        String penulis = input.nextLine();

                        list.tambahBuku(kode, judul, penulis, true);

                    } while (list.count() < 5);

                    System.out.println("Jumlah buku sudah memenuhi minimal 5.");
                    break;

                case 2:
                    list.hapusBuku();
                    break;

                case 3:
                    System.out.print("Masukkan Kode Buku: ");
                    String cari = input.nextLine();
                    list.cariBuku(cari);
                    break;

                case 4:
                    list.tampilkanBuku();
                    break;

                case 5:
                    System.out.println("Terima kasih!");
                    return;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

            // Konfirmasi lanjut
            System.out.print("\nIngin kembali ke menu? (y/n): ");
            lanjut = input.next().charAt(0);

        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("Program selesai. Terima kasih!");
        input.close();
    }
}