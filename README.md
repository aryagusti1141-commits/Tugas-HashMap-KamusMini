# Kamus Mini

Aplikasi kamus Inggris → Indonesia berbasis GUI JavaFX. Data kosakata disimpan dalam `java.util.HashMap` sehingga pencarian kata dilakukan lewat key dengan rata-rata waktu O(1).

Tugas kelompok Mata Kuliah Struktur Data (Pertemuan 12: HashMap), Program Studi Informatika, Universitas Muhammadiyah Malang.

## Anggota Kelompok

| No | Nama | NIM |
|----|------|-----|
| 1 | Arya Gusti Pramuditya | 202510370110217 |
| 2 | Muhammad Rasya Islamiyah Saputra | 202510370110185 |

## Fitur

1. **Pencarian kata lewat GUI.** Pengguna mengetik kata bahasa Inggris pada kolom *Kata*, lalu menekan tombol **Terjemahkan** atau tombol Enter. Artinya muncul pada kolom *Terjemahan*.
2. **125 kosakata.** Kata umum seperti benda sehari-hari, alam, makanan, kata kerja, kata sifat, warna, angka, dan bagian tubuh. Jumlah ini memenuhi syarat minimal 100 kosakata.
3. **Pencarian tidak membedakan huruf besar dan kecil.** Spasi di awal dan akhir diabaikan, jadi `Book`, `book`, dan ` book ` menghasilkan hasil yang sama.
4. **Penanganan exception.** Jika `get(k)` bernilai `null`, program melempar `NoSuchElementException`. Exception itu ditangkap dan program menampilkan kotak peringatan **"Kata tidak ada di kamus"**. Kolom *Kata* berubah merah dan kolom *Terjemahan* dikosongkan.

## Screenshot

### Kata ditemukan

Contoh: kata `pencil` menghasilkan `pensil`.

![Kata ditemukan](screenshots/kata-ditemukan.png)

### Kata tidak ditemukan

Contoh: kata `xyz` tidak ada di kamus, sehingga muncul peringatan.

![Kata tidak ditemukan](screenshots/kata-tidak-ada.png)

## Cara Kerja Program

- Pasangan kata (Inggris, Indonesia) disimpan dalam array `DATA`, lalu dimasukkan satu per satu ke `HashMap<String, String> kamus` melalui `kamus.put(...)` saat objek dibuat.
- Method `cari(String kata)` mengubah input menjadi huruf kecil, membuang spasi tepi, lalu memanggil `kamus.get(...)`. Hasil `null` memicu `NoSuchElementException`.
- Tombol **Terjemahkan** menangkap exception tersebut dan menampilkan `Alert` bertipe peringatan.

## Cara Menjalankan

Kebutuhan: JDK dan JavaFX SDK. Gunakan versi JavaFX yang sama dengan versi JDK.

**Lewat IntelliJ IDEA**

1. Tambahkan folder `lib` dari JavaFX SDK di *File → Project Structure → Libraries*.
2. Isi *VM options* pada Run Configuration:
   `--module-path "PATH_KE_JAVAFX_SDK\lib" --add-modules javafx.controls`
3. Jalankan class `KamusMini`.

**Lewat terminal**

```
javac --module-path "PATH_KE_JAVAFX_SDK\lib" --add-modules javafx.controls KamusMini.java
java --module-path "PATH_KE_JAVAFX_SDK\lib" --add-modules javafx.controls KamusMini
```

Ganti `PATH_KE_JAVAFX_SDK` dengan lokasi folder JavaFX SDK di komputer masing-masing.

## Struktur Berkas

```
KamusMini.java    program utama (GUI, HashMap, dan data 125 kosakata)
README.md         dokumentasi
screenshots/      gambar tampilan program
```
