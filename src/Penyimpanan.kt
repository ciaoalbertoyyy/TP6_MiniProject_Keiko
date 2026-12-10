import java.io.File
import java.time.LocalDate

object Penyimpanan {

    fun muat(file: File): MutableList<Tugas> {
        val hasil = mutableListOf<Tugas>()
        if (!file.exists()) return hasil

        try {
            for (baris in file.readLines()) {
                val bagian = baris.split(";")
                if (bagian.size != 5) continue
                val id = bagian[0].trim().toIntOrNull() ?: continue
                val judul = bagian[1].trim()
                val mapel = bagian[2].trim()
                val tenggat = try {
                    LocalDate.parse(bagian[3].trim())
                } catch (e: Exception) {
                    continue
                }
                val selesai = bagian[4].trim().toBooleanStrictOrNull() ?: continue
                if (judul.isNotBlank()) {
                    hasil.add(Tugas(id, judul, mapel, tenggat, selesai))
                }
            }
        } catch (e: Exception) {
            println("Gagal membaca berkas: ${e.message}")
        }
        return hasil
    }

    fun simpan(file: File, data: List<Tugas>) {
        try {
            val teks = data.joinToString("\n") {
                "${it.id};${it.judul};${it.mapel};${it.tenggat};${it.selesai}"
            }
            file.writeText(teks)
        } catch (e: Exception) {
            println("Gagal menyimpan berkas: ${e.message}")
        }
    }
}