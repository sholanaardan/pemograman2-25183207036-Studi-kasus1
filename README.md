# pemograman2-25183207036-Studi-kasus1

Nama  : Moch Sholana Ardan
NIM   : 25183207036
Kelas : PTI 3A

 Deskripsi
Program menghitung biaya sewa mobil dan motor memakai abstract class Kendaraan, subclass Mobil dan Motor, serta polymorphism.

 Cara Menjalankan
1. Buka project di NetBeans.
2. Klik kanan file Main.java, pilih Run File.

 Screenshot Output
<img width="1356" height="709" alt="Screenshot 2026-11-12 122358" src="https://github.com/user-attachments/assets/aedb82a5-a8de-4a2d-be1f-0d21fc19cd33" />


Jawaban Pertanyaan Analisis
1. Class Kendaraan dibuat abstract karena Kendaraan hanya konsep umum, bukan kendaraan nyata, dan cara menghitung biaya sewanya berbeda untuk tiap jenis (mobil memakai biaya sopir, motor memakai diskon). Dengan abstract method hitungBiayaSewa(), setiap subclass wajib membuat perhitungannya sendiri. Jika menulis new Kendaraan(...), program error saat dikompilasi karena abstract class tidak bisa dibuat objeknya secara langsung (pesan: Kendaraan is abstract; cannot be instantiated).
2. Keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan adalah polymorphism: semua kendaraan bisa diproses dengan satu perulangan dan memanggil method yang sama, sementara hasilnya mengikuti jenis objeknya masing-masing. Kode juga lebih singkat, total biaya mudah dihitung, dan jenis kendaraan baru bisa ditambahkan tanpa mengubah kode perulangan di Main.
