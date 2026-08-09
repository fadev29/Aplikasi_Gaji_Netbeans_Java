/*
Class AplikasiGaji adalah class utama (Main Class) pada program aplikasi penggajian karyawan. 
Class ini berfungsi sebagai titik awal saat aplikasi dijalankan.
*/

package com.mycompany.aplikasigaji;

public class AplikasiGaji {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new From_Login().setVisible(true);
        });
    }
}


/*
Aplikasi dijalankan
       ↓
main() berjalan
       ↓
EventQueue aktif
       ↓
Form Login dibuat
       ↓
Form Login ditampilkan
       ↓
User login
       ↓
Masuk ke Admin / Karyawan
*/