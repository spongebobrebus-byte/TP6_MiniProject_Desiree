//fun main() {
//    val daftarTugas = mutableListOf<String>()
//
//    while (true) {
//        println("\n=== AGENDA TUGAS ===")
//        println("1. Tambah tugas")
//        println("2. Lihat tugas")
//        println("0. Keluar")
//        print("Pilih menu: ")
//
//        when (readlnOrNull()) {
//            "1" -> {
//                print("Nama tugas: ")
//                val tugas = readlnOrNull().orEmpty()
//                if (tugas.isBlank()) println("Nama tugas tidak boleh kosong")
//                else daftarTugas.add(tugas)
//            }
//            "2" -> {
//                if (daftarTugas.isEmpty()) println("Belum ada tugas")
//                else daftarTugas.forEachIndexed { i, t -> println("${i + 1}. $t") }
//            }
//            "0", null -> break
//            else -> println("Pilihan tidak valid")
//        }
//    }

import java.io.File

fun main() {
    val file = File("agenda_tugas_tp6.txt")
    val daftar = Penyimpanan.muat(file)
    val service = TugasService(daftar)
    var pilihan: Int

    do {
        println("\n=== AGENDA TUGAS ===")
        println("1. Tambah tugas")
        println("2. Tampilkan tugas")
        println("3. Cari tugas")
        println("4. Ubah status")
        println("5. Simpan data")
        println("6. Hapus tugas")
        println("0. Keluar")
        print("Pilihan: ")
        pilihan = readln().toIntOrNull() ?: -1

        when (pilihan) {
            1 -> {
                print("ID tugas: ")
                val id = readln()
                print("Judul tugas: ")
                val judul = readln()
                println(if (service.tambah(id, judul))
                    "Tugas ditambahkan" else "Data tidak valid atau ID duplikat")
            }
            2 -> service.tampilkan()
            3 -> {
                print("ID yang dicari: ")
                val hasil = service.cari(readln())
                println(hasil ?: "Tugas tidak ditemukan")
            }
            4 -> {
                print("ID tugas: ")
                println(if (service.ubahStatus(readln()))
                    "Status diubah" else "Tugas tidak ditemukan")
            }
            5 -> {
                Penyimpanan.simpan(file, daftar)
                println("Data disimpan")
            }
            6 -> {
                print("ID tugas: ")
                println(if (service.hapus(readln()))
                    "Tugas dihapus" else "Tugas tidak ditemukan")
            }
            0 -> {
                Penyimpanan.simpan(file, daftar)
                println("Program selesai")
            }
            else -> println("Pilihan tidak tersedia")
        }
    } while (pilihan != 0)
}