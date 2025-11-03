# SIMS PPOB

## Deskripsi Proyek

SIMS PPOB adalah sebuah aplikasi backend RESTful API yang dirancang untuk mensimulasikan layanan Payment Point Online Bank (PPOB). Aplikasi ini menangani otentikasi pengguna, manajemen profil, layanan PPOB, transaksi seperti top-up dan pembayaran, serta menampilkan informasi melalui banner.

---

## Fitur Utama

- **Registrasi dan Login Pengguna** (berbasis JWT)
- **Manajemen Profil Pengguna** (update profil & gambar)
- **Manajemen Layanan PPOB**
- **Sistem Banner** untuk informasi
- **Transaksi Top-Up Saldo**
- **Transaksi Pembayaran Layanan**
- **Melihat Riwayat Transaksi**

## Arsitektur & Teknologi

Aplikasi ini dibangun menggunakan **Layered Architecture** yang umum pada aplikasi Spring Boot untuk memisahkan setiap concern.

- **Controller:** Menerima request HTTP dan meneruskannya ke service layer.
- **Service:** Berisi logika bisnis utama aplikasi.
- **Repository:** Bertanggung jawab untuk akses data ke database menggunakan Spring Data JPA.
- **Model:** Representasi entitas data (tabel database).
- **Security:** Menggunakan Spring Security dengan JSON Web Token (JWT) untuk otentikasi dan otorisasi.

---

### Visualiasi

```mermaid
flowchart TD
    subgraph Client["Client Frontend / Postman"]
        A[HTTP Request JSON]
    end

    subgraph WebLayer["Controller Layer"]
        B[Controller Spring REST Controller]
    end

    subgraph ServiceLayer["Service Layer"]
        C[Service Business Logic ]
    end

    subgraph RepositoryLayer["Repository Layer"]
        D[Repository Spring Data JPA]
    end

    subgraph Database["Database"]
        E[Database PostgreSQL]
    end

    subgraph Security["Security  JWT"]
        F1[Authentication Filter -> Validasi Token]
        F2[JWT Util Generate & Validate Token]
        F3[UserDetailsService Load User Info]
    end

    A -->|HTTP Request| F1
    F1 -->|Valid JWT| B
    B --> C
    C --> D
    D --> E
    E --> D
    D --> C
    C --> B
    B -->|HTTP Response JSON| A

    F1 --> F2
    F2 --> F3


    classDef layer fill:#3c3836,stroke:#928374,stroke-width:1px,color:#ebdbb2;
    classDef db fill:#458588,stroke:#83a598,stroke-width:1px,color:#ebdbb2;
    classDef sec fill:#b57614,stroke:#d79921,stroke-width:1px,color:#ebdbb2;
    classDef client fill:#504945,stroke:#a89984,stroke-width:1px,color:#ebdbb2;
    class A client;
    class B,C,D,E layer;
    class E db;
    class F1,F2,F3 sec;
```

---

### Database Schema

![Database Schema](images/database.png)

---

### Tech Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Security**
- **Spring Data JPA**
- **Maven**
- **Database Relasional** (e.g., PostgreSQL)
- **Docker**
- **OpenAPI (Swagger)** untuk dokumentasi API.

## Dokumentasi API

Dokumentasi API tersedia melalui Swagger UI. Setelah aplikasi berjalan, Anda dapat mengaksesnya di:

```
http://localhost:8080/api-docs
```

---

### Preview Dokumentasi API

![OpenAPI Documentation](images/demo_openapi.png)

---

## Cara Menjalankan Proyek

### Prasyarat

- Java JDK 21 atau lebih tinggi
- Maven
- Docker & Docker Compose (Opsional, untuk kemudahan)

### Konfigurasi

1.  Salin file `.env.example` menjadi `.env`.
    ```bash
    cp .env.example .env
    ```
2.  Sesuaikan konfigurasi database dan variabel lingkungan lainnya di dalam file `.env`.

### Menjalankan dengan Maven

```bash
./mvnw spring-boot:run
```

### Menjalankan dengan Docker

Perintah ini akan membuild image dan menjalankan container sesuai dengan yang ada di `docker-compose.yml`.

```bash
docker compose up -d --build
```
