public class DLLAntrian {
    NodeAntrian head;
    NodeAntrian tail;
    int nomor = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahAntrian(Pembeli pembeli) {
        NodeAntrian newNode =
                new NodeAntrian(tail, nomor, pembeli, null);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        System.out.println("Antrian berhasil ditambahkan");
        nomor++;
    }

    public void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        NodeAntrian current = head;
        System.out.println("======================================");
        System.out.println("Daftar Antrian");
        System.out.println("======================================");
        while (current != null) {
            System.out.println("No Antrian : " + current.nomorAntrian);
            System.out.println("Nama       : " + current.pembeli.namaPembeli);
            System.out.println("No HP      : " + current.pembeli.noHp);
            System.out.println("--------------------------------------");
            current = current.next;
        }
    }

    public NodeAntrian hapusAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return null;
        }
        NodeAntrian removed = head;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        return removed;
    }
}