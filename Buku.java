public class Buku {
    Node head;

    // Tambah buku 
    public void tambahBuku(String kode, String judul, String penulis, boolean showMessage) {
        Node newNode = new Node(kode, judul, penulis);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        if (showMessage) {
            System.out.println("Data berhasil ditambahkan!");
        }
    }

    // Hapus buku 
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        System.out.println("Data buku terakhir berhasil dihapus");
    }

    // Cari buku
    public void cariBuku(String kode) {
        Node temp = head;

        while (temp != null) {
            if (temp.kodeBuku.equalsIgnoreCase(kode)) {
                System.out.println("Buku ditemukan:");
                System.out.println("Kode: " + temp.kodeBuku);
                System.out.println("Judul: " + temp.judul);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Buku tidak ditemukan");
    }

    // Tampilkan semua buku
    public void tampilkanBuku() {
        if (head == null) {
            System.out.println("Data kosong");
            return;
        }

        Node temp = head;
        int count = 0;

        System.out.println("Daftar Buku:");
        while (temp != null) {
            System.out.println("Kode: " + temp.kodeBuku + " | Judul: " + temp.judul + " | Penulis: " + temp.penulis);
            temp = temp.next;
            count++;
        }

        System.out.println("Total Buku: " + count);
    }

    // Hitung jumlah buku
    public int count() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }
}