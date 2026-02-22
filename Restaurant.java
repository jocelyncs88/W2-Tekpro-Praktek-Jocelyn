public class Restaurant {
    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private static byte id = 0;

    public Restaurant() {
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
    }


public void tambahMenuMakanan(String nama, double harga, int stok) {
    this.nama_makanan[id] = nama;
    this.harga_makanan[id] = harga;
    this.stok[id] = stok;
}

public void tampilMenuMakanan() {
    for (int i = 0; i < id; i++) {
        if (!isOutOfStock(i)) {
            System.out.println(
                nama_makanan[i] + "[" + stok[i] + "]" + "\tRp. " + harga_makanan[i]
            );
        }
    }
}

public boolean isOutOfStock(int id) {
    if (stok[id] == 0) {
        return true;
    } else {
        return false;
    }
}

public static void nextId() {
    id++;
}

public String getNamaMakanan(int index){
    return nama_makanan[index];
}

public double getHargaMakanan(int index){
    return harga_makanan[index];
}

public int getStok(int index){
    return stok[index];
}

public void setStok(int index, int stokTerbaru) {
    if (stokTerbaru >= 0){
        stok[index] = stokTerbaru;
    } else {
        System.out.println("Tidak valid! Stok tidak bisa negatif.");
    }
}

public void pesanMenu(int index, int jmlPesan){ //index menentukan menu, misalnya 0 adalah index untuk menu nasi goreng
    //validasi index menu sebelum cek stok
    if (index < 0 || index >= id){
        System.out.println("Menu tidak ditemukan!");
        return;
    }

    //validasi jmlPesan (tidak boleh negatif atau 0)
    if (jmlPesan <=0){
        System.out.println("Jumlah pesan tidak valid!");
        return;
    }

    String nama = nama_makanan[index];
    double harga = harga_makanan[index];
    int stokSekarang = stok[index];
    double total;

    //validasi stok
    if (stokSekarang == 0){
        System.out.println("Mohon maaf, stok menu ini kosong.");
    } else if (jmlPesan > stokSekarang){
        System.out.println("Mohon maaf,  stok tidak mencukupi");
    } else{
        stok[index] = stokSekarang - jmlPesan;
        total = harga * jmlPesan;
        System.out.println("Pesanan berhasil!");
        System.out.println(
            "Pesanan Anda:" + 
            "\nMenu: " + nama + 
            "\nJumlah: " + jmlPesan + 
            "\nTotal: " + total
        );
    }
}
}