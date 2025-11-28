/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**package view;

/**
 *
 * @author LENOVO
 */

package view;

import controller.MahasiswaController;
import model.MahasiswaDAO;
import java.util.Scanner;

public class MahasiswaView {
    public static void main(String[] args) {
        MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
        MahasiswaController mahasiswaController = new MahasiswaController(mahasiswaDAO);

        Scanner scanner = new Scanner(System.in);
        int pilihan;

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tampilkan Semua Mahasiswa");
            System.out.println("2. Tambah Mahasiswa");
            System.out.println("3. Update Mahasiswa");
            System.out.println("4. Hapus Mahasiswa");
            System.out.println("5. Cek Koneksi Database");
            System.out.println("6. Keluar");
            System.out.print("PILIH OPSI: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Input harus berupa angka!");
                scanner.next(); // buang input salah
                continue;
            }

            pilihan = scanner.nextInt();
            scanner.nextLine(); // bersihkan newline

            switch (pilihan) {
                case 1:
                    mahasiswaController.displayAllMahasiswa();
                    break;

                case 2:
                    System.out.print("Masukkan NPM: ");
                    String npm = scanner.nextLine();

                    System.out.print("Masukkan Nama: ");
                    String nama = scanner.nextLine();

                    System.out.print("Masukkan Semester: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Semester harus angka!");
                        scanner.next();
                    }
                    int semester = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Masukkan IPK: ");
                    while (!scanner.hasNextFloat()) {
                        System.out.println("IPK harus angka (contoh: 3.5)!");
                        scanner.next();
                    }
                    float ipk = scanner.nextFloat();
                    scanner.nextLine();

                    mahasiswaController.addMahasiswa(npm, nama, semester, ipk);
                    break;

                case 3:
                    System.out.print("Masukkan ID mahasiswa: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Masukkan NPM: ");
                    String npmBaru = scanner.nextLine();

                    System.out.print("Masukkan Nama: ");
                    String namaBaru = scanner.nextLine();

                    System.out.print("Masukkan Semester: ");
                    int semesterBaru = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Masukkan IPK: ");
                    float ipkBaru = scanner.nextFloat();
                    scanner.nextLine();

                    mahasiswaController.updateMahasiswa(id, npmBaru, namaBaru, semesterBaru, ipkBaru);
                    break;

                case 4:
                    System.out.print("Masukkan ID Mahasiswa: ");
                    int idHapus = scanner.nextInt();
                    scanner.nextLine();
                    mahasiswaController.deleteMahasiswa(idHapus);
                    break; // ✅ Diperbaiki

                case 5:
                    mahasiswaController.checkDatabaseConnection();
                    break;

                case 6:
                    mahasiswaController.closeConnection();
                    System.out.println("Program selesai.");
                    return;

                default:
                    System.out.println("Input tidak valid, coba lagi.");
            }
        }
    }
}
