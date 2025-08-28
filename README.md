# 🧮 Shopping Calculator Application

## 📑 Deskripsi
Buatkan sebuah aplikasi kalkulator tagihan belanja berbasis CLI (Command Line Interface) menggunakan bahasa pemrograman Java untuk mengelola daftar belanja harian.

## 🕰️ Waktu Pengerjaan
**1 jam**

## 🎯 Tujuan Challenge
Menguji kemampuan peserta dalam :
- Pemahaman Java fundamental (variabel, tipe data, operator)
- Penggunaan struktur kontrol (if/else, switch, loop)
- Penerapan OOP sederhana (class, object, method)
- Penggunaan ArrayList
- Input/Output handling
- Problem solving dan logical thinking

## 🔎 Spesifikasi Aplikasi

### 🪶 Fitur yang Harus Ada:
1. **Tambah Data Barang**
    - Input nama barang
    - Input harga satuan
    - Input jumlah barang
    - Contoh tampilan :
      === ADD ITEM ===
      Item name: coffee
      Price: 35000
      Quantity: 2
      Item successfully added!

2. **Menampilkan Daftar Belanja**
    - Tampilkan semua barang yang sudah ditambahkan
    - Format: No | Nama Barang | Harga | Jumlah | Subtotal
    - Contoh tampilan :
      === SHOPPING LIST ===
      No. | Item Name | Price | Qty | Subtotal
      ----------------------------------------
        1. | coffee     | 35000.00 |   2 | 70000.00
        2. | tea        | 25000.00 |   3 | 75000.00

3. **Menghitung Total Belanja**
    - Hitung total seluruh belanja
    - Terapkan sistem diskon:
        - Total >= Rp 500.000: diskon 10%
        - Total >= Rp 200.000: diskon 5%
        - Total < Rp 200.000: tidak ada diskon
    - Contoh tampilan :
      === CALCULATE TOTAL ===
      Subtotal: 145000.00
      Total Payment: 145000.00

4. **Menu Interaktif**
    - Menu pilihan yang user-friendly
    - Validasi input user

## Kriteria Penilaian
1. **Fungsionalitas (40%)**: Apakah aplikasi berjalan sesuai spesifikasi?
2. **Kode Quality (30%)**: Apakah kode rapi, terstruktur, dan mudah dibaca?
3. **Error Handling (20%)**: Apakah aplikasi menangani input yang salah dengan baik?
4. **Kreativitas (10%)**: Fitur tambahan atau improvement yang dibuat

## Cara Menjalankan
```bash
javac ShoppingCalculator.java
java ShoppingCalculator
```

## Contoh Output yang Diharapkan
```
===== SHOPPING CALCULATOR =====
1. Add Item
2. Display Shopping List
3. Calculate Total
4. Exit
Choose menu: 1

=== ADD ITEM ===
Item name: Buku
Price: 50000
Quantity: 3
Item successfully added!

Press Enter to continue...
```

## Tips
- Fokus pada fungsionalitas dasar terlebih dahulu
- Gunakan nama variabel dan method yang deskriptif
- Tambahkan komentar jika diperlukan
- Test edge cases (input kosong, angka negatif, dll)

## Catatan Penting
- Tidak diperbolehkan menggunakan library eksternal
- Kode harus bisa di-compile dan dijalankan tanpa error
- Pastikan format output sesuai dengan contoh
- push di gitlab dengan repo shopping-calculator-app dan kirim link repo ke discord mega pangastuti


**Selamat mengerjakan dan good luck!**
