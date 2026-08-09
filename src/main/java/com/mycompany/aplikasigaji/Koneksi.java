/*


Class ini digunakan untuk membuat koneksi antara aplikasi Java dan database PostgreSQL online di Neon.

Fungsinya:
    1.Menghubungkan aplikasi ke database Neon
    2.Menyimpan koneksi agar tidak dibuat berulang kali
    3.Menjadi pusat koneksi untuk semua menu

Contoh penggunaan:
    1.Login
    2.Data Karyawan
    3.Data Gaji
    4.Data Bonus
    5.Data Potongan
    6.Slip Gaji

Semua mengambil koneksi dari class ini.


*/


package com.mycompany.aplikasigaji;
//Digunakan untuk koneksi database.
import java.sql.Connection; // Jembatan antara Java dan PostgreSQL
import java.sql.DriverManager; // Membuka koneksi database.

// Deklarasi Class
public class Koneksi {
    
    // Variabel Koneksi : Hanya bisa diakses dari class ini.
    private static Connection koneksi;
    
    // Method getKoneksi() : Mengambil koneksi database.
    public static Connection getKoneksi() {
        
        // Cek Koneksi Null
        if (koneksi == null) {

            try {
                // jdbc:postgresql Artinya :  Java menggunakan PostgreSQL.
                // URL Database Neon
                String url =
                "jdbc:postgresql://ep-fragrant-pine-ao59ev76-pooler.c-2.ap-southeast-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require";
                
                // Username Database
                String user = "neondb_owner";
                
                // Password Database
                String password = "npg_ExFLcVBh81zC";
                
                
                // Load Driver PostgreSQL : Supaya Java tahu cara konek ke PostgreSQL.
                Class.forName("org.postgresql.Driver");
                
                // Membuat Koneksi : Membuka koneksi ke database Neon.
                koneksi = DriverManager.getConnection(
                        url,
                        user,
                        password
                );
                // Pesan Berhasil
                System.out.println("Koneksi Neon Berhasil");
                
                
             // Error Handling
            } catch (Exception e) {

                System.out.println("Koneksi gagal: " + e.getMessage());

            }
        }

        return koneksi;
    }
}

/*

Aplikasi dijalankan
↓
Koneksi.getKoneksi()
↓
Cek koneksi null?
↓
Ya
↓
Load PostgreSQL Driver
↓
Koneksi ke Neon Database
↓
Berhasil
↓
Return koneksi
↓
Dipakai semua menu


*/