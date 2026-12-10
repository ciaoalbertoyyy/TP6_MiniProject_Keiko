import java.time.LocalDate

data class Tugas(
    val id: Int,
    val judul: String,
    val mapel: String,
    val tenggat: LocalDate,
    var selesai: Boolean = false
)