# Kursus Masak (Spring Boot + H2)

Proyek contoh manajemen kursus masak menggunakan Spring Boot 3, Spring Data JPA, Thymeleaf, dan H2.

## Persyaratan

- Java 17+
- Maven (atau gunakan Maven Wrapper `mvnw`/`mvnw.cmd`)

## Menjalankan Aplikasi

### macOS / Linux

```bash
mvn clean spring-boot:run
```

### Windows

Jika memakai Maven Wrapper:

```bat
mvnw.cmd clean spring-boot:run
```

Jika Maven sudah terpasang di PATH:

```bat
mvn clean spring-boot:run
```

## Konfigurasi Database

- H2 in-memory: lihat `src/main/resources/application.properties` (url `jdbc:h2:mem:kursusmasak`).
- Konsol H2: buka `http://localhost:8080/h2-console`, JDBC URL sesuaikan dengan konfigurasi.

## Fitur Utama

- CRUD Instruktur (`/instruktur`)
- CRUD Peserta (`/peserta`)
- CRUD Kursus Masak (`/kursus`) dengan relasi ke Instruktur dan Peserta

## Struktur Penting

- Model: `src/main/java/com/kursusmasak/model/`
- Controller: `src/main/java/com/kursusmasak/controller/`
- Repository: `src/main/java/com/kursusmasak/repository/`
- View (Thymeleaf): `src/main/resources/templates/`
- Konfigurasi: `src/main/resources/application.properties`

## Alur Dasar

1. Jalankan aplikasi.
2. Buka `http://localhost:8080/`.
3. Tambah Instruktur, Peserta, lalu buat Kursus dengan memilih Instruktur dan Peserta.

## Catatan Pengembangan

- Jika ingin menyimpan data ke file H2, ganti URL ke `jdbc:h2:file:./kursusmasak;AUTO_SERVER=TRUE;DB_CLOSE_ON_EXIT=FALSE` (pastikan file tidak dipakai proses lain).
- Lombok dipakai; jika IDE belum mengenali, aktifkan annotation processing. Getter/setter manual sudah disediakan pada model agar binding tetap aman.
