5.2
1. berfungsi untuk menukar posisi dua elemen yang berdekatan jika elemen sebelumnya
lebih besar dari elemen sesudahnya

2. int min = i;
for (int j = i+1; j < jumData; j++) {
    if (data[j] < data[min]) {
        min = j;
    }
}
Variabel min menyimpan indeks elemen terkecil. Loop mencari di sisa array,
dan jika ditemukan elemen yang lebih kecil, indeksnya disimpan ke min.
Setelah loop selesai, elemen terkecil ditukar ke posisi i

3. j >= 0  memastikan indeks j tidak melewati batas kiri array (tidak negatif)
data[j] > temp  mengecek apakah elemen sebelumnya lebih besar dari elemen yang
sedang disisipkan = temp, edua kondisi harus terpenuhi agar pergeseran terus dilakukan

4. berfungsi untuk menggeser elemen ke kanan satu posisi untuk membuat ruang kosong bagi elemen yang akan disisipkan

5.3.4

1. a. Karena pada Bubble Sort, setelah iterasi ke-i, elemen terbesar sudah berada di posisi
paling akhir. Iterasi terakhir tidak perlu dilakukan karena tinggal 1 elemen yang sudah
pasti di posisi benar
b. Setiap kali iterasi i selesai, 1 elemen di akhir array sudah berada di posisi yang
benar dan tidak perlu dibandingkan lagi
c. Perulangan i berlangsung 49 kali (dari i=0 sampai i=48, karena i < 50-1), jumlah tahap bubble sort = 49 tahap

5.3.7
berfungsi untuk mencari indeks mahasiswa dengan IPK terkecil
di antara elemen dari posisi i+1 sampai akhir array. Variabel idxMin menyimpan
posisi elemen terkecil yang ditemukan. Setelah pencarian selesai, elemen di posisi
idxMin akan ditukar dengan elemen di posisi i, sehingga elemen terkecil berpindah
ke posisi yang seharusnya

5.4.3
mengubah > menjadi <, kondisi pergeseran terjadi ketika elemen
sebelumnya lebih kecil dari temp. Artinya, elemen yang lebih besar akan selalu
diletakkan di depan, sehingga hasil akhir adalah urutan dari IPK tertinggi ke terendah (DESC)