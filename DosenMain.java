import java.util.Scanner;

public class DosenMain {
    public static void main(String[] args) {
        Scanner doesnt   = new Scanner(System.in);
        DataDosen doesnn = new DataDosen();
        int pilihan;

        do {
            System.out.println("\n========== MENU DATA DOSEN ==========");
            System.out.println("1. Tambah Data Dosen");
            System.out.println("2. Tampil Data Dosen");
            System.out.println("3. Sorting ASC (Bubble Sort (termuda ke tertua) )");
            System.out.println("4. Sorting DSC (Selection Sort (tertua ke termuda) )");
            System.out.println("5. Insertion Sort (ASC)");
            System.out.println("0. Keluar");
            System.out.print("Pilihan = ");
            pilihan = doesnt.nextInt();
            doesnt.nextLine(); 

            switch (pilihan) {
                case 1:
                    System.out.print("Kode Dosen  = ");
                    String kode = doesnt.nextLine();
                    System.out.print("Nama Dosen  = ");
                    String nama = doesnt.nextLine();
                    System.out.print("Jenis Kelamin (L/P) = ");
                    String jkStr = doesnt.nextLine();
                    boolean jk = jkStr.equalsIgnoreCase("L");
                    System.out.print("Usia        = ");
                    int usia = doesnt.nextInt();
                    doesnt.nextLine();

                    Dosen d = new Dosen(kode, nama, jk, usia);
                    doesnn.tambah(d);
                    System.out.println("Data dosen berhasil ditambahkan");
                    break;

                case 2:
                    System.out.println("\n===== DATA SELURUH DOSEN =====");
                    doesnn.tampil();
                    break;

                case 3:
                    doesnn.SortingASC();
                    System.out.println("\n===== DATA DOSEN SORTING ASC (termuda ketertua) =====");
                    doesnn.tampil();
                    break;

                case 4:
                    doesnn.sortingDSC();
                    System.out.println("\n===== DATA DOSEN SORTING DSC (tertua ketermuda) =====");
                    doesnn.tampil();
                    break;

                case 5:
                    doesnn.insertionSort();
                    System.out.println("\n===== DATA DOSEN INSERTION SORT ASC =====");
                    doesnn.tampil();
                    break;

                case 0:
                    System.out.println("Terima kasih, program selesai");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 0);

    }
}