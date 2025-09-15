package koperasidemo;

public class Anggota {
    private String nama, nomorKTP;
    private double jumlahPinjaman, limitPinjaman;

    public Anggota(String nomorKTP, String nama, double limitPinjaman) {
        this.nomorKTP = nomorKTP;
        this.nama = nama;
        this.limitPinjaman = limitPinjaman;
        this.jumlahPinjaman = 0.0;
    }

    public String getNomorKTP() { 
        return nomorKTP; 
    }

    public String getNama() { 
        return nama; 
    }

    public double getLimitPinjaman() { 
        return limitPinjaman; 
    }

    public double getJumlahPinjaman() { 
        return jumlahPinjaman; 
    }

    public void pinjam(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pinjaman harus positif.");
            return;
        }
        if (this.jumlahPinjaman + jumlah > this.limitPinjaman) {
            System.out.println("Maaf, melebihi limit pinjaman!");
        } else {
            this.jumlahPinjaman += jumlah;
            System.out.println("Pinjaman sebesar " + jumlah + " disetujui.");
        }
    }

    public void angsur(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah angsuran harus positif.");
            return;
        }
        double minAngsuran = this.jumlahPinjaman * 0.10;
        if (this.jumlahPinjaman > 0 && jumlah < minAngsuran) {
            System.out.println("Maaf, angsuran harus 10% dari jumlah pinjaman.");
            return;
        }
        if (jumlah > this.jumlahPinjaman) {
            System.out.println("Angsuran melebihi jumlah pinjaman saat ini. Sisa pinjaman akan menjadi 0.");
            this.jumlahPinjaman = 0;
        } else {
            this.jumlahPinjaman -= jumlah;
            System.out.println("Angsuran sebesar " + jumlah + " diterima.");
        }
    }
}
