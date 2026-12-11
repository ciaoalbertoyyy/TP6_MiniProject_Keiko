# TP6 MiniProject Keiko

Aplikasi konsol berbasis Kotlin untuk mencatat dan memantau tugas sekolah, dikelola dengan Git dan GitHub.

**Nama siswa:** Keiko Aurellia

## Latar Belakang dan Masalah

Siswa sering lupa tugas dan tenggat karena pencatatan tugas tidak teratur. Proyek ini menyediakan program sederhana untuk mencatat, mencari, dan memantau status tugas dalam satu tempat. Proyek ini juga menjadi latihan dasar penggunaan Git: commit, branch fitur, merge, dan push ke GitHub.

## Pengguna dan Tujuan

- **Pengguna utama:** siswa.
- **Tujuan aplikasi:** membantu siswa mencatat tugas, mencari tugas, mengubah status (belum/selesai), dan menyimpan data agar tidak hilang saat program ditutup.

## Fitur Utama

| No | Fitur | Keterangan |
|----|-------|------------|
| 1 | Tambah tugas | Input judul, mata pelajaran, dan tenggat. Id dibuat otomatis. |
| 2 | Tampilkan tugas | Menampilkan seluruh tugas beserta status. |
| 3 | Cari tugas | Pencarian berdasarkan kata kunci pada judul. |
| 4 | Ubah status | Mengubah status tugas antara belum dan selesai berdasarkan id. |
| 5 | Simpan data | Menyimpan data ke berkas `tugas.txt`. |
| 6 | Hapus tugas | Menghapus tugas berdasarkan id. |
| 7 | Filter status | Menampilkan hanya tugas selesai atau hanya yang belum selesai. |

Validasi yang diterapkan: judul dan mata pelajaran tidak boleh kosong, tenggat harus berformat `yyyy-MM-dd`, id dan pilihan menu harus berupa angka, serta tanda `;` tidak boleh dipakai pada isian (karena dipakai sebagai pemisah berkas).

## Teknologi dan Struktur Berkas

- Bahasa: Kotlin
- IDE: IntelliJ IDEA
- Penyimpanan: berkas teks `tugas.txt` (format `id;judul;mapel;tenggat;selesai`)
- Version control: Git dan GitHub

```
TP6_MiniProject_Keiko/
├── src/
│   ├── Main.kt            # menu utama dan