fun main() {
    println("Nama Proyek: TP6 MiniProject Keiko")
    println("Dibuat oleh: Keiko Aurellia")
    println()

    var jalan = true
    while (jalan) {
        tampilkanMenu()
        print("Pilih menu: ")
        when (readlnOrNull()?.trim()) {
            "1" -> tampilkanInfo()
            "2" -> {
                println("Terima kasih, program selesai.")
                jalan = false
            }
            else -> println("Pilihan tidak valid, coba lagi.")
        }
        println()
    }
}

fun tampilkanMenu() {
    println("=== MENU ===")
    println("1. Lihat info proyek")
    println("2. Keluar")
}

fun tampilkanInfo() {
    println("--- Info Proyek ---")
    println("Nama    : TP6 MiniProject Keiko")
    println("Pembuat : Keiko Aurellia")
    println("Tujuan  : Latihan dasar Git dan Kotlin")
}