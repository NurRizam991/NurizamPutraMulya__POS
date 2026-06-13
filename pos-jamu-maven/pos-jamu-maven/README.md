# POS Penjualan Jamu - Maven Spring Boot MySQL

Aplikasi web POS untuk penjualan jamu tradisional. Project ini menggunakan Maven sehingga bisa dibuka di NetBeans dan VS Code.

## Fitur
- Dashboard interaktif
- CRUD produk jamu
- CRUD customer
- CRUD supplier
- Kasir penjualan
- Riwayat transaksi
- Detail/cetak nota
- Stok produk otomatis berkurang setelah transaksi
- Database MySQL

## Kebutuhan
- JDK 17
- Maven
- MySQL Server / XAMPP
- NetBeans atau VS Code

## Setup Database
Buka phpMyAdmin atau MySQL client, lalu jalankan:

```sql
CREATE DATABASE pos_jamu_db;
```

Atau import file `database.sql`.

## Konfigurasi Database
File konfigurasi ada di:

```text
src/main/resources/application.properties
```

Default:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pos_jamu_db?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=
```

Jika MySQL kamu memakai password, isi bagian `spring.datasource.password`.

## Menjalankan di VS Code
1. Buka VS Code
2. Pilih `File > Open Folder`
3. Pilih folder `pos-jamu-maven`
4. Buka terminal
5. Jalankan:

```bash
mvn spring-boot:run
```

## Menjalankan di NetBeans
1. Buka NetBeans
2. Pilih `File > Open Project`
3. Pilih folder `pos-jamu-maven`
4. Klik kanan project
5. Pilih `Run`

## Akses Aplikasi
Setelah berjalan, buka browser:

```text
http://localhost:8080
```

## Catatan
Tabel database akan dibuat otomatis karena konfigurasi:

```properties
spring.jpa.hibernate.ddl-auto=update
```
