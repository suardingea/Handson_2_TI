package Taks1;

public class NamingConvention {
    public static void main(String[] args) {
        // Buatlah variabel dengan nama yang mengikuti camelCase
        // untuk data mahasiswa berikut:
        // - nama lengkap mahasiswa
        // - nomor induk mahasiswa
        // - IPK semester lalu
        // - status aktif kuliah
        // - alamat rumah
        // - jumlah SKS yang diambil

        // Contoh:
        String namaLengkapMahasiswa = "Suardin Gea";
        String nimMahasiswa ="2481006";
                double ipkMahasiswa= Double.parseDouble("3.45");
                        boolean statusAktifKuliah = true;
                        String alamatAktif = "Sumatra Utara, Provinsi Nias Utara, Kab. Nias Utara,Kec.Afulu,Desa Lauru fadoro";
                        int jumlahSks = 22;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("Nama Lengkap: "+namaLengkapMahasiswa);
        System.out.println("Nim Mahasiswa: "+nimMahasiswa);
        System.out.println("IPK Mahasiswa: "+ipkMahasiswa);
        System.out.println("Status Aktif Kuliah: "+ (statusAktifKuliah ? "Aktif":"Tidak Aktif"));
        System.out.println("Alamat: "+alamatAktif);
        System.out.println("Jumlah Sks: "+jumlahSks);
        // Lengkapi output di sini
    }
}