import java.time.LocalDate
import java.time.format.DateTimeParseException

class TugasService(private val daftar: MutableList<Tugas>) {

    // Mengembalikan pesan kesalahan, atau null jika berhasil
    fun tambah(judul: String, mapel: String, tenggatTeks: String): String? {
        if (judul.isBlank()) return "Judul tidak boleh kosong"
        if (mapel.isBlank()) return "Mata pelajaran tidak boleh kosong"
        if (judul.contains(";") || mapel.contains(";")) return "Tanda ; tidak boleh dipakai"

        val tenggat = try {
            LocalDate.parse(tenggatTeks.trim())
        } catch (e: DateTimeParseException) {
            return "Format tenggat harus yyyy-MM-dd, contoh 2026-12-31"
        }

        val idBaru = (daftar.maxOfOrNull { it.id } ?: 0) + 1
        daftar.add(Tugas(idBaru, judul.trim(), mapel.trim(), tenggat))
        return null
    }

    fun tampilkan() {
        if (daftar.isEmpty()) {
            println("Belum ada tugas")
            return
        }
        for ((indeks, tugas) in daftar.withIndex()) {
            println("${indeks + 1}. ${format(tugas)}")
        }
    }

    fun cari(kataKunci: String): List<Tugas> =
        daftar.filter { it.judul.contains(kataKunci.trim(), ignoreCase = true) }

    fun ubahStatus(id: Int): Boolean {
        val tugas = daftar.find { it.id == id } ?: return false
        tugas.selesai = !tugas.selesai
        return true
    }

    fun format(tugas: Tugas): String {
        val status = if (tugas.selesai) "Selesai" else "Belum"
        return "[${tugas.id}] ${tugas.judul} | ${tugas.mapel} | Tenggat: ${tugas.tenggat} | $status"
    }
    fun hapus(id: Int): Boolean = daftar.removeIf { it.id == id }
    fun filterStatus(selesai: Boolean): List<Tugas> =
        daftar.filter { it.selesai == selesai }
}