public class DLLPesanan {

    NodePesanan head;
    NodePesanan tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(Pesanan pesanan, String namaPembeli) {
        NodePesanan newNode =
                new NodePesanan(tail, pesanan, namaPembeli, null);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void sortingPesanan() {
        if (head == null) {
            return;
        }
        boolean swapped;
        do {
            swapped = false;
            NodePesanan current = head;
            while (current.next != null) {

                if (current.pesanan.namaPesanan.compareToIgnoreCase(
                        current.next.pesanan.namaPesanan) > 0) {

                    Pesanan tempPesanan = current.pesanan;
                    String tempNama = current.namaPembeli;

                    current.pesanan = current.next.pesanan;
                    current.namaPembeli = current.next.namaPembeli;

                    current.next.pesanan = tempPesanan;
                    current.next.namaPembeli = tempNama;

                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void tampilPesanan() {

        if (isEmpty()) {
            System.out.println("Belum ada pesanan");
            return;
        }
        sortingPesanan();
        NodePesanan current = head;
        int total = 0;
        System.out.println("==========================================");
        System.out.println("LAPORAN PESANAN");
        System.out.println("==========================================");
        while (current != null) {
            System.out.println("Kode Pesanan : " + current.pesanan.kodePesanan);
            System.out.println("Nama Pesanan : " + current.pesanan.namaPesanan);
            System.out.println("Harga        : " + current.pesanan.harga);
            System.out.println("Pembeli      : " + current.namaPembeli);
            System.out.println("------------------------------------------");
            total += current.pesanan.harga;
            current = current.next;
        }
        System.out.println("Total Pendapatan : " + total);
    }
}