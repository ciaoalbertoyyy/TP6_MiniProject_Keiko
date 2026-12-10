import java.io.File

fun main() {
    val file = File("tugas.txt")
    val daftar = Penyimpanan.muat(file)
    val service = TugasService(daftar)
    var jalan = true

    while (jalan) {
        println("\n=== AGENDA TUGAS SISWA ===")
        println("1. Tambah tugas")
        println("2. Tampilkan tugas")
        println("3. Cari tugas")
        println("4. Ubah status")
        println("5. Simpan data")
        println("6. Hapus tugas")
        println("0. Keluar")
        print("Pilihan: ")
        val pilihan = readlnOrNull()?.trim()?.toIntOrNull()

        when (pilihan) {
            1 -> {
                print("Judul tugas: ")
                val judul = readlnOrNull() ?: ""
                print("Mata pelajaran: ")
                val mapel = readlnOrNull() ?: ""
                print("Tenggat (yyyy-MM-dd): ")
                val tenggat = readlnOrNull() ?: ""
                val error = service.tambah(judul, mapel, tenggat)
                println(error ?: "Tugas ditambahkan")
            }

            2 -> service.tampilkan()
            3 -> {
                print("Kata kunci judul: ")
                val hasil = service.cari(readlnOrNull() ?: "")
                if (hasil.isEmpty()) println("Tugas tidak ditemukan")
                else hasil.forEach { println(service.format(it)) }
            }

            4 -> {
                print("ID tugas: ")
                val id = readlnOrNull()?.trim()?.toIntOrNull()
                if (id == null) println("ID harus berupa angka")
                else println(if (service.ubahStatus(id)) "Status diubah" else "Tugas tidak ditemukan")
            }

            5 -> {
                Penyimpanan.simpan(file, daftar)
                println("Data disimpan")
            }

            6 -> {
                print("ID tugas yang dihapus: ")
                val id = readlnOrNull()?.trim()?.toIntOrNull()
                if (id == null) println("ID harus berupa angka")
                else println(if (service.hapus(id)) "Tugas dihapus" else "Tugas tidak ditemukan")
            }

            7 -> {
                print("Tampilkan (1 = Selesai, 2 = Belum): ")
                val input = readlnOrNull()?.trim()
                if (input != "1" && input != "2") {
                    println("Pilihan harus 1 atau 2")
                } else {
                    val hasil = service.filterStatus(input == "1")
                    if (hasil.isEmpty()) println("Tidak ada tugas dengan status tersebut")
                    else hasil.forEach { println(service.format(it)) }
                }
            }
            0 -> {
                Penyimpanan.simpan(file, daftar)
                println("Program selesai")
                jalan = false
            }

            else -> println("Pilihan tidak tersedia")
        }
    }
}