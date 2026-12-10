fun main() {
    val daftarTugas = mutableListOf<String>()

    while (true) {
        println("\n=== AGENDA TUGAS ===")
        println("1. Tambah tugas")
        println("2. Lihat tugas")
        println("0. Keluar")
        print("Pilih menu: ")

        when (readlnOrNull()) {
            "1" -> {
                print("Nama tugas: ")
                val tugas = readlnOrNull().orEmpty()
                if (tugas.isBlank()) println("Nama tugas tidak boleh kosong")
                else daftarTugas.add(tugas)
            }
            "2" -> {
                if (daftarTugas.isEmpty()) println("Belum ada tugas")
                else daftarTugas.forEachIndexed { i, t -> println("${i + 1}. $t") }
            }
            "0", null -> break
            else -> println("Pilihan tidak valid")
        }
    }
}