import java.util.Scanner;
public class MahasiswaDemo {

    public static void main(String[] args) {
        Scanner coolyeah = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa yang akan diinput: ");
        int jumlah = coolyeah.nextInt();
        coolyeah.nextLine(); 

        MahasiswaBerprestasi list = new MahasiswaBerprestasi(jumlah);

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n--- Masukkan Data Mahasiswa ke-" + i + " ---");
            System.out.print("NIM   : ");
            String nim = coolyeah.nextLine();
            System.out.print("Nama  : ");
            String nama = coolyeah.nextLine();
            System.out.print("Kelas : ");
            String kelas = coolyeah.nextLine();
            System.out.print("IPK   : ");
            double ipk = coolyeah.nextDouble();
            coolyeah.nextLine(); 

            Mahasiswa24 mhs = new Mahasiswa24(nim, nama, kelas, ipk);
            list.tambah(mhs);
        }

        int pilihan;
        do {
            System.out.println("\n========== MENU SORTING MAHASISWA ==========");
            System.out.println("1. Tampil Data");
            System.out.println("2. Bubble Sort   - DESC (IPK tertinggi ke terendah)");
            System.out.println("3. Selection Sort - ASC (IPK terendah ke tertinggi)");
            System.out.println("4. Insertion Sort - ASC (IPK terendah ke tertinggi)");
            System.out.println("5. Insertion Sort - DESC (IPK tertinggi ke terendah)");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = coolyeah.nextInt();
            coolyeah.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n===== DATA MAHASISWA =====");
                    list.tampil();
                    break;

                case 2:
                    list.bubbleSort();
                    System.out.println("\n===== DATA SETELAH BUBBLE SORT - DESC =====");
                    list.tampil();
                    break;

                case 3:
                    list.selectionSort();
                    System.out.println("\n===== DATA SETELAH SELECTION SORT - ASC =====");
                    list.tampil();
                    break;

                case 4:
                    list.insertionSort();
                    System.out.println("\n===== DATA SETELAH INSERTION SORT - ASC =====");
                    list.tampil();
                    break;

                case 5:
                    list.insertionSortDesc();
                    System.out.println("\n===== DATA SETELAH INSERTION SORT - DESC =====");
                    list.tampil();
                    break;

                case 0:
                    System.out.println("Program selesai, terima kasih");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi");
            }

        } while (pilihan != 0);

    }
}

