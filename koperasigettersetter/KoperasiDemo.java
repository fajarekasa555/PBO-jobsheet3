package koperasigettersetter;

public class KoperasiDemo {
    public static void main(String[] args) {
        Anggota anggota1 = new Anggota("Super Udin", "Jl. Mawar No. 1");
        System.out.println("Simpanan " + anggota1.getNama() + "\t : Rp." + anggota1.getSimpanan());

        anggota1.setNama("Udin");
        anggota1.setAlamat("Jl. Merdeka No. 1");
        anggota1.setor(100000);
        System.out.println("Simpanan " + anggota1.getNama() + "\t : Rp." + anggota1.getSimpanan());

        anggota1.pinjam(5000);
        System.out.println("Simpanan " + anggota1.getNama() + "\t : Rp." + anggota1.getSimpanan());
    }
}
