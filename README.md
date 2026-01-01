
---

# 💄 Program Kasir Skincare

### 🧑‍💻 Identitas

* **Nama:** Jingga Maulidhina
* **NIM:** 202410370110045
* **Mata Kuliah:** Pemrograman Lanjut

---

## 📝 Deskripsi Program

Program **Kasir Skincare** ini dibuat menggunakan bahasa pemrograman **Java** sebagai simulasi sistem kasir pada toko skincare.
Program ini memungkinkan pengguna untuk:

* Melihat daftar produk skincare yang tersedia.
* Memilih produk yang ingin dibeli beserta jumlahnya.
* Menghitung total harga pembelian.
* Menampilkan struk pembelian di akhir transaksi.

Struktur program menerapkan **konsep Pemrograman Berorientasi Objek (OOP)** seperti **class, interface, inheritance, dan enkapsulasi** untuk membangun sistem yang modular dan mudah dikembangkan.

---

## 📂 Struktur File

Program terdiri dari beberapa file utama berikut:

```
├── CashierSkincare.java
├── MenuItem.java
├── Product.java
└── Purchaseable.java
```

### 1. `CashierSkincare.java`

Kelas utama yang menangani seluruh proses transaksi kasir.
Berfungsi untuk:

* Menampilkan daftar produk.
* Memproses pilihan dan jumlah produk yang dibeli.
* Menghitung total harga.
* Menampilkan hasil akhir transaksi (struk pembelian).

### 2. `MenuItem.java`

Kelas yang merepresentasikan satu item menu atau produk.
Menyimpan informasi seperti:

* Nama produk
* Harga produk
  Kelas ini sering digunakan untuk membangun daftar menu produk dalam kasir.

### 3. `Product.java`

Kelas ini berisi data dan atribut yang mendefinisikan produk skincare.
Biasanya mencakup **nama**, **harga**, dan mungkin **kategori produk** (seperti toner, serum, atau moisturizer).

### 4. `Purchaseable.java`

Sebuah **interface** yang digunakan untuk memastikan kelas produk yang dapat dibeli memiliki method-method dasar seperti:

* `getPrice()`
* `getName()`
  Interface ini membantu menjaga konsistensi antar kelas yang berhubungan dengan transaksi pembelian.

---

## ⚙️ Cara Kerja Program

1. Saat dijalankan, program menampilkan **daftar produk skincare** lengkap dengan harga.
2. Pengguna memilih produk yang ingin dibeli dan menentukan jumlahnya.
3. Program menghitung total harga semua produk yang dibeli.
4. Setelah semua transaksi selesai, sistem akan menampilkan **struk pembelian** berisi daftar produk dan total harga akhir.

---

## ▶️ Cara Menjalankan Program

1. Pastikan sudah menginstal **Java JDK** di komputer.
2. Simpan semua file `.java` dalam satu folder.
3. Jalankan program utama dengan:

   ```bash
   java CashierSkincare
   ```

---

## 💡 Contoh Output

```
=== Kasir Skincare ===
1. Serum - Rp150000
2. Toner - Rp120000
3. Sunscreen - Rp100000
4. Moisturizer - Rp130000

Pilih produk (nomor): 1
Jumlah: 2

Tambahkan produk lagi? (y/n): n

=== Struk Pembelian ===
Serum x2 = Rp300000
-------------------------
Total Bayar: Rp300000
Terima kasih telah berbelanja!
```

---

## 🧠 Konsep OOP yang Diterapkan

Program ini menggunakan beberapa konsep penting dalam **Pemrograman Berorientasi Objek (OOP)**:

* **Encapsulation** → atribut dan method diatur agar data aman dan hanya bisa diakses melalui method tertentu.
* **Inheritance** → kelas seperti `Product` dapat diwariskan ke kelas lain jika ingin membuat jenis produk baru.
* **Interface Implementation** → `Purchaseable` digunakan untuk mendefinisikan perilaku umum pada objek yang bisa dibeli.
* **Polymorphism** → objek dari kelas yang berbeda bisa diperlakukan sebagai satu tipe umum saat pembelian.

---

## 📚 Tujuan Pembelajaran

Pembuatan program ini bertujuan untuk:

* Menerapkan konsep **OOP dalam Java**.
* Melatih kemampuan membuat sistem modular dengan beberapa kelas dan interface.
* Mengasah pemahaman tentang alur transaksi sederhana berbasis console.

---

