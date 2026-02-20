import java.util.Arrays;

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
       if (stok >=0 && harga >= 0)  {
           this.harga_makanan[id] = harga;
           this.stok[id] = stok;
           nextId();
       } else {
           if (harga < 0) try {
               throw new Exception("Harga tidak boleh kurang dari 0!");
           } catch (Exception e) {
               throw new RuntimeException(e);
           }
           if (stok < 0) try {
               throw new Exception("Stok tidak boleh kurang dari 0!");
           } catch (Exception e) {
               throw new RuntimeException(e);
           }
       }
    }

    public void pesanMenuMakanan(String nama, int jumlah) {
        int index = Arrays.asList(nama_makanan).indexOf(nama);
        if (index >= 0) {
            setStok(index, getStok(index)-jumlah);
        } else {
            throw new RuntimeException(nama + " tidak ditemukan!");
        }
    }

    public String getNamaMakanan(int id) {
        return nama_makanan[id];
    }

    public int getStok(int id) {
        return stok[id];
    }

    public double getHarga(int id) {
        return harga_makanan[id];
    }

    public void setStok(int id, int stok) {
        this.stok[id] = stok;
        if (stok<0) {
            try {
                throw new Exception("Stok tidak mencukupi! Stok saat ini: " + getStok(id));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void setHarga(int id, int harga) {
        this.harga_makanan[id] = harga;
        if  (harga<0) {
            try {
                throw new Exception("Harga tidak boleh kurang dari 0!");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void setNamaMakanan(int id, String nama) {
        this.nama_makanan[id] = nama;
    }


    public void tampilMenuMakanan() {
        for (int i = 0; i < id; i++) {
            if (!isOutOfStock(i)) {
                System.out.println(
                        getNamaMakanan(i)+ "[" + getStok(i) + "]" + "\tRp. " + getHarga(i)
                );
            }
        }
    }

    public boolean isOutOfStock(int i) {
        if (getStok(i) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void nextId() {
        id++;
    }

}

