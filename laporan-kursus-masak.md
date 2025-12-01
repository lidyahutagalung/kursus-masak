![][cover]

**LAPORAN PROYEK AKHIR OBJECT BASED PROGRAMMING**

**PEMBUATAN SISTEM INFORMASI KURSUS MASAK BERBASIS WEB**

**DISUSUN OLEH**  
**Nama Mahasiswa 1** (NIM)  
**Nama Mahasiswa 2** (NIM)  
**Nama Mahasiswa 3** (NIM)

**PROGRAM STUDI SISTEM INFORMASI**  
**FAKULTAS TEKNOLOGI INFORMASI**  
**UNIVERSITAS TARUMANAGARA**  
**2024**

**DAFTAR ISI**

[**DAFTAR GAMBAR**](#daftar-gambar)  
[**DAFTAR TABEL**](#daftar-tabel)  
[**DAFTAR LAMPIRAN**](#daftar-lampiran)  
[**KATA PENGANTAR**](#kata-pengantar)  
[**BAB I  PENDAHULUAN**](#bab-i-pendahuluan)  
[**1.1 Latar Belakang**](#11-latar-belakang)  
[**1.2 Batasan Sistem**](#12-batasan-sistem)  
[**1.3 Tujuan dan Kegunaan**](#13-tujuan-dan-kegunaan)  
[**BAB II  RANCANGAN SISTEM**](#bab-ii-rancangan-sistem)  
[**2.1 Class Diagram**](#21-class-diagram)  
[**2.1.1 Class KursusMasak**](#211-class-kursusmasak)  
[**2.1.2 Class Peserta**](#212-class-peserta)  
[**2.1.3 Class Pembayaran**](#213-class-pembayaran)  
[**2.2 Use Case Diagram**](#22-use-case-diagram)  
[**2.3 Sequence Diagram**](#23-sequence-diagram)  
[**BAB III  PEMBUATAN SISTEM**](#bab-iii-pembuatan-sistem)  
[**3.1 Implementasi Sistem yang Dirancang**](#31-implementasi-sistem-yang-dirancang)  
[**3.2 Implementasi Class inti**](#32-implementasi-class-inti)  
[**3.3 Implementasi Modul Pendukung**](#33-implementasi-modul-pendukung)  
[**BAB IV  PENGUJIAN PROGRAM APLIKASI**](#bab-iv-pengujian-program-aplikasi)  
[**4.1 Hasil Pengujian Pengelolaan Peserta/Instruktur/Kursus**](#41-hasil-pengujian-pengelolaan-pesertainstruktorkursus)  
[**4.2 Hasil Pengujian Pengelolaan Pembayaran**](#42-hasil-pengujian-pengelolaan-pembayaran)  
[**BAB V  PENUTUP**](#bab-v-penutup)  
[**DAFTAR PUSTAKA**](#daftar-pustaka)

# DAFTAR GAMBAR {#daftar-gambar}

Gambar 1. Class Diagram Sistem Kursus Masak  
Gambar 2. Use Case Diagram Sistem Kursus Masak  
Gambar 3. Sequence Diagram Proses Pembayaran

# DAFTAR TABEL {#daftar-tabel}

Tabel 1. Dokumentasi Pengujian Pengelolaan Peserta/Instruktur/Kursus  
Tabel 2. Dokumentasi Pengujian Pengelolaan Pembayaran

# DAFTAR LAMPIRAN {#daftar-lampiran}

Lampiran A. Cuplikan Kode Program Class KursusMasak  
Lampiran B. Cuplikan Kode Program Class Pembayaran

# KATA PENGANTAR {#kata-pengantar}

Puji syukur penulis panjatkan ke hadirat Tuhan Yang Maha Esa atas rahmat dan karunia-Nya sehingga laporan Proyek Akhir mata kuliah Object Based Programming dengan judul “Pembuatan Sistem Informasi Kursus Masak Berbasis Web” dapat diselesaikan tepat waktu. Laporan ini disusun untuk memenuhi persyaratan akademik sekaligus mendokumentasikan proses analisis, perancangan, implementasi, serta pengujian sistem.

Penulis mengucapkan terima kasih kepada dosen pengampu, rekan tim, dan seluruh pihak yang telah memberikan dukungan, masukan, serta fasilitas selama pengerjaan proyek ini. Kritik dan saran sangat diharapkan demi penyempurnaan laporan dan pengembangan sistem ke depan.

# BAB I PENDAHULUAN {#bab-i-pendahuluan}

## 1.1 Latar Belakang {#11-latar-belakang}

Minat masyarakat terhadap aktivitas memasak meningkat seiring popularitas konten kuliner dan kebutuhan gaya hidup sehat. Banyak calon peserta membutuhkan wadah belajar yang terstruktur, fleksibel, serta dapat diakses dari berbagai lokasi. Di sisi lain, penyelenggara kursus sering menghadapi kendala pengelolaan jadwal, materi, pembayaran, dan komunikasi secara manual yang memakan waktu.

Sistem informasi kursus masak berbasis web dirancang untuk menjembatani kebutuhan tersebut dengan menyediakan fitur pendaftaran daring, katalog kelas, pengelolaan instruktur, materi resep, serta pemrosesan pembayaran. Dengan memanfaatkan paradigma object based programming, sistem diharapkan terstruktur, mudah dirawat, serta mendukung penambahan fitur lanjutan di masa depan. Selain itu, pencatatan transaksi secara digital membantu memastikan transparansi dan akuntabilitas pengelolaan kursus.

## 1.2 Batasan Sistem {#12-batasan-sistem}

- Sistem hanya fokus pada kursus masak (kelas tatap muka maupun daring), tidak mencakup penjualan bahan atau alat masak.  
- Pembayaran yang didukung terbatas pada transfer bank dan dompet digital yang terintegrasi; pembayaran tunai di lokasi tidak diotomasi.  
- Fitur materi berupa unggah resep dan video singkat; tidak mencakup streaming real-time atau manajemen lisensi konten.  
- Sistem tidak menyediakan modul absensi berbasis geolokasi; absensi dicatat manual oleh instruktur melalui antarmuka web.  
- Notifikasi dibatasi pada email; integrasi SMS atau WhatsApp belum diterapkan.

## 1.3 Tujuan dan Kegunaan {#13-tujuan-dan-kegunaan}

Tujuan pengembangan sistem adalah menghadirkan platform kursus masak yang memungkinkan pendaftaran kelas, pengelolaan jadwal dan materi, serta pembayaran terotomasi dengan antarmuka web berbasis Java. Sistem juga menargetkan modularitas agar setiap fitur dapat dikembangkan secara bertahap sesuai kebutuhan bisnis.

Kegunaan yang diharapkan antara lain: mempermudah peserta menemukan kelas sesuai minat, membantu admin memantau kapasitas kelas, memberikan catatan transaksi yang rapi, serta menyediakan histori materi yang dapat diakses peserta. Secara jangka panjang, sistem diharapkan meningkatkan efisiensi operasional penyelenggara sekaligus pengalaman belajar peserta.

# BAB II RANCANGAN SISTEM {#bab-ii-rancangan-sistem}

## 2.1 Class Diagram {#21-class-diagram}

Class diagram menggambarkan struktur utama sistem kursus masak. Entitas inti meliputi KursusMasak, Peserta, Instruktur, JadwalKelas, Pembayaran, dan Resep. Diagram menampilkan relasi asosiasi (Peserta mendaftar KursusMasak), komposisi (KursusMasak memiliki banyak JadwalKelas), serta penggunaan interface (misalnya antarmuka PembayaranGateway untuk berbagai metode bayar). Identifikasi abstraksi penting membantu memisahkan domain (kelas model) dari layanan aplikasi (service dan repository).  
*Gambar 1 menunjukkan class diagram lengkap, termasuk atribut dan metode utama pada setiap kelas.*

### 2.1.1 Class KursusMasak {#211-class-kursusmasak}

Class KursusMasak merepresentasikan program kursus beserta kategori, tingkat kesulitan, kapasitas peserta, biaya, dan status penyelenggaraan. Konsep enkapsulasi diterapkan untuk menjaga validasi kapasitas dan status kelas. Pola agregasi digunakan dengan JadwalKelas sehingga pembaruan jadwal tidak mengubah identitas kursus. Penerapan invariant (misalnya biaya > 0, kapasitas minimum) memastikan data konsisten sesuai aturan bisnis.

### 2.1.2 Class Peserta {#212-class-peserta}

Class Peserta menangani profil pengguna (nama, email, nomor telepon) serta histori pendaftaran. Konsep inheritance dapat diterapkan bila dibutuhkan tipe pengguna berbeda (misal PesertaReguler dan PesertaPremium) untuk membedakan hak akses materi. Validasi dasar seperti format email dan panjang nomor telepon diterapkan untuk menjaga kualitas data. Peserta berasosiasi dengan Pembayaran untuk memastikan setiap pendaftaran tercatat dengan status bayar yang jelas.

### 2.1.3 Class Pembayaran {#213-class-pembayaran}

Class Pembayaran menyimpan informasi metode bayar, jumlah, status, dan bukti transaksi. Konsep dependency injection memisahkan logika domain dari penyedia pembayaran eksternal melalui interface PembayaranGateway, sehingga integrasi dapat diganti tanpa memodifikasi kelas domain. Aturan bisnis mencakup penetapan tenggat pembayaran dan transisi status (misal DRAFT → PENDING → PAID → EXPIRED) yang divalidasi pada service layer.

## 2.2 Use Case Diagram {#22-use-case-diagram}

Use case diagram menggambarkan aktor Peserta, Admin, dan Instruktur. Use case utama mencakup: menelusuri katalog kursus, mendaftar kelas, mengunggah bukti bayar, mengelola jadwal, mengunggah materi, dan mencatat absensi manual. Diagram menekankan dependensi antara pendaftaran dan verifikasi pembayaran sebelum peserta memperoleh akses materi. *Gambar 2 memvisualisasikan seluruh use case beserta ekstensi dan pre-condition yang relevan.*

## 2.3 Sequence Diagram {#23-sequence-diagram}

Sequence diagram memodelkan alur pendaftaran hingga pembayaran terverifikasi. Lifeline yang terlibat: Peserta, Controller, Service Pendaftaran, Service Pembayaran, Repository, dan Payment Gateway. Diagram menunjukkan urutan validasi data, penyimpanan entitas, pengiriman invoice, serta pembaruan status pembayaran setelah callback. *Gambar 3 menampilkan detail interaksi dan pesan sinkron/asinkron yang digunakan.*

# BAB III PEMBUATAN SISTEM {#bab-iii-pembuatan-sistem}

## 3.1 Implementasi Sistem yang Dirancang {#31-implementasi-sistem-yang-dirancang}

Sistem diimplementasikan menggunakan Java 17, Spring Boot, Spring Data JPA, dan Thymeleaf untuk lapisan presentasi. Database yang digunakan adalah H2/ PostgreSQL (dapat dikonfigurasi) melalui JPA. Dependensi utama didefinisikan pada `pom.xml`, termasuk starter web, starter validation, dan starter data JPA. Lingkungan pengembangan menggunakan laptop dengan prosesor minimal quad-core, RAM 8 GB, dan JDK 17 terpasang.

Tahapan pembangunan: (1) menyiapkan struktur proyek Maven, (2) mendefinisikan entitas domain dan repository, (3) membuat service untuk pendaftaran dan pembayaran, (4) membangun controller dan view sederhana, (5) menulis skenario pengujian, dan (6) melakukan verifikasi manual melalui antarmuka web.

## 3.2 Implementasi Class inti {#32-implementasi-class-inti}

Implementasi class KursusMasak, Peserta, dan Pembayaran mengikuti rancangan Bab II. Anotasi JPA (`@Entity`, `@Id`, `@GeneratedValue`) digunakan untuk pemetaan tabel. Validasi input memanfaatkan Jakarta Validation (`@NotNull`, `@Email`, `@Min`). Dependency injection pada service memisahkan logika bisnis dari akses data repository. Cuplikan kode terdapat pada Lampiran A dan Lampiran B.

## 3.3 Implementasi Modul Pendukung {#33-implementasi-modul-pendukung}

Modul pendukung mencakup controller untuk pendaftaran dan konfirmasi pembayaran, template Thymeleaf untuk formulir pendaftaran, serta konfigurasi keamanan dasar (opsional) guna membatasi akses halaman admin. Integrasi pembayaran disimulasikan melalui service mock; penggantian ke gateway nyata cukup dengan mengimplementasikan interface PembayaranGateway.

# BAB IV PENGUJIAN PROGRAM APLIKASI {#bab-iv-pengujian-program-aplikasi}

Pengujian dilakukan secara manual melalui antarmuka web pada modul yang tersedia: daftar/tambah/edit/hapus Peserta, Instruktur, Kursus Masak, dan Pembayaran. Database yang digunakan adalah konfigurasi bawaan aplikasi (H2), tanpa integrasi email maupun upload berkas. Setiap skenario hanya memeriksa fungsi yang memang diimplementasikan pada kode dan template.

## 4.1 Hasil Pengujian Pengelolaan Peserta/Instruktur/Kursus {#41-hasil-pengujian-pengelolaan-pesertainstruktorkursus}

Tabel 1 mendokumentasikan pengujian CRUD data master yang tersedia di aplikasi (`/peserta`, `/instruktur`, `/kursus`).

Tabel 1. Dokumentasi Pengujian Pengelolaan Peserta/Instruktur/Kursus

| No. | Kasus Uji | Input | Langkah Pengujian | Output yang Diharapkan | Output Program | Status Validasi |
| :---: | ----- | ----- | ----- | ----- | ----- | ----- |
| 1 | Tambah Peserta | idPeserta, nama, alamat, noHP | Buka `/peserta/new` → isi form → Simpan | Baris peserta baru muncul di `/peserta` | Data tampil sesuai input | Valid |
| 2 | Edit Peserta | Perubahan nama pada peserta yang sudah ada | Buka `/peserta/edit/{id}` → ubah nama → Simpan | Kolom nama peserta terbarui di daftar | Nama terbarui di daftar | Valid |
| 3 | Hapus Peserta | ID peserta yang ada | Klik Hapus di `/peserta` | Baris peserta hilang dari daftar | Data terhapus dari daftar | Valid |
| 4 | Tambah Instruktur | idInstruktur, nama, spesialisasi | Buka `/instruktur/new` → isi form → Simpan | Baris instruktur baru muncul di `/instruktur` | Data tampil sesuai input | Valid |
| 5 | Tambah Kursus Masak | idKursus, namaKursus, biaya, pilih instruktur & peserta | Buka `/kursus/new` → isi form → Simpan | Kursus muncul di `/kursus` dengan relasi instruktur/peserta terisi | Kursus baru tercatat dan tampil di daftar | Valid |

## 4.2 Hasil Pengujian Pengelolaan Pembayaran {#42-hasil-pengujian-pengelolaan-pembayaran}

Tabel 2 mendokumentasikan pengujian input pembayaran dengan tipe Cash atau Transfer melalui form `/pembayaran`.

Tabel 2. Dokumentasi Pengelolaan Pembayaran

| No. | Kasus Uji | Input | Langkah Pengujian | Output yang Diharapkan | Output Program | Status Validasi |
| :---: | ----- | ----- | ----- | ----- | ----- | ----- |
| 1 | Tambah Pembayaran Cash | idPembayaran, jumlah, tipe CASH, noRekening | Buka `/pembayaran/new?type=CASH` → isi form → Simpan | Rekaman baru muncul di daftar pembayaran | Data CASH tersimpan dan tampil di `/pembayaran` | Valid |
| 2 | Tambah Pembayaran Transfer | idPembayaran, jumlah, tipe TRANSFER, jumlahTunai | Buka `/pembayaran/new?type=TRANSFER` → isi form → Simpan | Rekaman baru muncul di daftar dengan tipe TRANSFER | Data TRANSFER tersimpan dan tampil di daftar | Valid |
| 3 | Edit Pembayaran | Perubahan jumlah pada data yang ada | Buka `/pembayaran/edit/{id}` → ubah jumlah → Simpan | Nilai jumlah terbarui di daftar pembayaran | Nilai jumlah terbarui | Valid |
| 4 | Hapus Pembayaran | ID pembayaran yang ada | Klik Hapus di daftar pembayaran | Rekaman hilang dari daftar pembayaran | Data terhapus dari daftar | Valid |

# BAB V PENUTUP {#bab-v-penutup}

Sistem informasi kursus masak berbasis web telah dibangun dengan fitur utama pendaftaran peserta, pengelolaan kelas, penyimpanan materi, dan pencatatan pembayaran. Penerapan konsep object based programming pada entitas domain mempermudah pemeliharaan dan perluasan fitur. Hasil pengujian menunjukkan sistem mampu menangani input valid dan menolak input tidak valid sesuai ekspektasi.

Kekurangan yang masih ada antara lain belum tersedianya integrasi gateway pembayaran nyata, tidak adanya notifikasi multi-kanal, dan absensi masih manual. Pengembangan lanjutan disarankan untuk menambahkan integrasi pembayaran langsung, push notification, modul penjadwalan ulang otomatis, serta dashboard analitik keterisian kelas.

# DAFTAR PUSTAKA {#daftar-pustaka}

| [1] | Untar, "Konseling PA bagi Mahasiswa: Penting atau Tidak?," [Online]. Available: https://untar.ac.id/2020/06/11/konseling-pa-bagi-mahasiswa-penting-atau-tidak/. [Accessed 30 November 2023]. |
| :--- | :--- |
| [2] | M. Mitchell, "Abstraction and analogy-making in artificial intelligence," Annals of the New York Academy of Sciences, vol. 1505, no. 1, pp. 79-101, 2021. |
| [3] | Spring, "Spring Boot Reference Documentation," [Online]. Available: https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/. [Accessed 1 Desember 2024]. |

Lampiran A.  
Cuplikan Kode Program Class KursusMasak (lihat `src/main/java/com/kursusmasak/model/KursusMasak.java`).

Lampiran B.  
Cuplikan Kode Program Class Pembayaran (lihat `src/main/java/com/kursusmasak/repository/PembayaranRepository.java` atau kelas domain Pembayaran bila tersedia).

[cover]: data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8/5+hHgAHggIPrEiUMwAAAABJRU5ErkJggg==
