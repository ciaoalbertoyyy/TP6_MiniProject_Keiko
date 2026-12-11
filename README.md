# Agenda Tugas Siswa (TP6 MiniProject Keiko)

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
  src/
    Main.kt           - menu utama dan alur program
    Model.kt          - data class Tugas
    TugasService.kt   - logika tambah, tampil, cari, ubah status, hapus, filter
    Penyimpanan.kt    - baca dan tulis berkas tugas.txt
  .gitignore
  README.md
```

## Cara Menjalankan

1. Clone repository:
   ```
   git clone https://github.com/ciaoalbertoyyy/TP6_MiniProject_Keiko.git
   ```
2. Buka folder proyek di IntelliJ IDEA (pastikan plugin Kotlin aktif).
3. Buka `src/Main.kt`, lalu klik ikon panah hijau di samping `fun main()` dan pilih **Run 'MainKt'**.
4. Ketik pilihan menu pada jendela Run di bagian bawah, lalu tekan Enter.

Berkas `tugas.txt` dibuat otomatis saat data pertama kali disimpan.

## Contoh Penggunaan atau Output

```
=== AGENDA TUGAS SISWA ===
1. Tambah tugas
2. Tampilkan tugas
3. Cari tugas
4. Ubah status
5. Simpan data
6. Hapus tugas
7. Filter tugas berdasarkan status
0. Keluar
Pilihan: 1
Judul tugas: Latihan Git
Mata pelajaran: Pemrograman
Tenggat (yyyy-MM-dd): 2026-12-20
Tugas ditambahkan

Pilihan: 2
1. [1] Latihan Git | Pemrograman | Tenggat: 2026-12-20 | Belum
```

## Hasil Pengujian

| Skenario | Hasil yang diharapkan |
|----------|-----------------------|
| Tambah tugas dengan data valid | Muncul pesan "Tugas ditambahkan" |
| Tambah tugas dengan judul kosong | Muncul pesan kesalahan, program tetap berjalan |
| Tenggat berformat salah (`31-12-2026`) | Muncul pesan format tenggat, program tetap berjalan |
| Cari dengan kata kunci yang ada / tidak ada | Tugas cocok tampil / muncul "Tugas tidak ditemukan" |
| Ubah status dengan id valid / tidak ada | Status berubah / muncul "Tugas tidak ditemukan" |
| Hapus tugas dengan id valid | Tugas hilang dari daftar |
| Input id berupa huruf | Muncul "ID harus berupa angka" |
| Filter status selesai / belum | Hanya tugas dengan status tersebut yang tampil |
| Keluar lalu jalankan ulang | Data tugas yang tersimpan masih ada |

## Pembagian Tugas dan Branch

Proyek ini dikerjakan secara individu oleh Keiko Aurellia. Setiap fitur dikerjakan di branch terpisah, diuji, lalu digabung ke `main`.

| Branch | Isi |
|--------|-----|
| `main` | Versi stabil yang sudah diuji |
| `fitur-menu` | Menu sederhana pada program |
| `fitur-info` | Menu interaktif dan tampilan info proyek |
| `fitur-hapus` | Hapus tugas berdasarkan id |
| `fitur-filter` | Filter tugas berdasarkan status |

## Riwayat Pengembangan Ringkas

1. Menyiapkan struktur awal mini project
2. `docs:` tambah judul, deskripsi masalah, dan nama siswa pada README
3. `feat:` tambah Main.kt untuk menampilkan nama proyek
4. `fix:` tambah nama pembuat pada output program
5. `feat:` tambah menu sederhana pada program (`fitur-menu`)
6. `feat:` tambah menu interaktif dan tampilan info proyek (`fitur-info`)
7. `feat:` Agenda Tugas Siswa (tambah, tampil, cari, ubah status, simpan data)
8. `feat:` tambah fitur hapus tugas berdasarkan id (`fitur-hapus`)
9. `feat:` tambah filter tugas berdasarkan status selesai/belum (`fitur-filter`)

Riwayat lengkap dapat dilihat dengan `git log --oneline --graph --all`.

## Keterbatasan dan Rencana Pengembangan

**Keterbatasan:**
- Aplikasi berbasis konsol, tanpa tampilan grafis.
- Satu pengguna, tanpa login dan tanpa notifikasi tenggat.
- Data disimpan di berkas teks sederhana, sehingga isian tidak boleh mengandung tanda `;`.
- Hasil pengujian dilakukan secara manual.

**Rencana pengembangan:**
- Pengurutan tugas berdasarkan tenggat.
- Statistik jumlah tugas selesai dan belum selesai.
- Pengingat untuk tugas yang mendekati atau melewati tenggat.
- Fitur edit judul, mapel, dan tenggat tugas.
