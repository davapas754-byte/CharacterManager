## TP14 — Character Manager Sprint #6 (Form Input, Validasi & Analisis MVC)

### 📸 Screenshot Pengujian Form & Validasi (3 Screenshot)
1. **Error Nama Kosong**: `[screenshots/sprint-6/Screenshot 2026-12-04 150116.png]`
2. **Error Nama Duplikat**: `[screenshots/sprint-6/Screenshot 2026-12-04 150130.png]`
3. **Sukses Menambahkan Karakter (Kartu Baru Tampil)**: `[screenshots/sprint-6/Screenshot 2026-12-04 150155.png]`

### 🧪 Tabel Uji Validasi & Catatan Perbaikan
| Input (Nama, Role, Level) | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
| :--- | :--- | :--- | :--- |
| `""`, `WARRIOR`, `5` | Ditolak; pesan nama kosong, border merah, fokus ke field nama | `[Isi hasil nyata]` | View (`CharacterFormPanel`) |
| `"A"`, `ARCHER`, `3` | Ditolak; pesan panjang nama minimal 2 karakter, border merah | `[Isi hasil nyata]` | View (`CharacterFormPanel`) |
| `"  Arthur"`, `WARRIOR`, `4` | Ditolak; pesan nama tidak boleh diawali spasi ganda | `[Isi hasil nyata]` | View (`CharacterFormPanel`) |
| `"Arthur@123"`, `ROGUE`, `2` | Ditolak; pesan format karakter tidak valid | `[Isi hasil nyata]` | View (`CharacterFormPanel`) |
| `"Arthur"` (duplikat), `MAGE`, `4` | Ditolak; pesan nama sudah digunakan, daftar tidak bertambah | `[Isi hasil nyata]` | View (`validateName`) + Model (`isNameTaken`) |
| `"Gandalf"`, `MAGE`, `75` | Ditolak; pesan `MAGE` maksimal level 60 tampil dari `IllegalArgumentException` | `[Isi hasil nyata]` | Model (`Character` / `IllegalArgumentException`) |
| `"Kael"`, `MAGE`, `60` | Diterima; kartu baru muncul di daftar & statistik/list di-refresh | `[Isi hasil nyata]` | Valid (View + Model) |
| `"  Illidan  "`, `ROGUE`, `12` | Nama di-`trim()` menjadi `"Illidan"`, diterima & tampil di daftar | `[Isi hasil nyata]` | View (`trim()`) + Model (`Character`) |

- **Catatan Perbedaan Hasil Nyata vs Harapan & Tindakan Perbaikan:** `[Tuliskan jika ada perbedaan antara hasil nyata dan harapan saat pengujian—misalnya urutan pengecekan spasi ganda vs trim, pesan exception yang muncul, atau pemulihan border—serta perbaikan yang dilakukan pada kode; jika seluruh kasus sudah sesuai, tuliskan bahwa semua skenario berjalan sesuai harapan.]`

### 🧩 Aturan Validasi Tambahan & Penempatan Lapisan
- **Larangan Nama Diawali Spasi Ganda (`View`):** Diletakkan di `CharacterFormPanel` karena berkaitan langsung dengan pemeriksaan format mentah input pengguna pada form sebelum dilakukan normalisasi `trim()` dan pembuatan objek.
- **Batas Maksimal Total Karakter (`Model` — `MAX_CHARACTERS = 20`) & Batas Level `MAGE` Maksimal `60` (`Model`):** Diletakkan di lapisan `Model` (`CharacterManager` dan `Character`) karena menjaga integritas data dan aturan domain harus berlaku secara konsisten meski data berasal dari luar form.

### ⚠️ Kompromi Sementara pada Sprint #6
Pada Sprint #6, penanganan aksi tombol pada `CharacterFormPanel` masih menggunakan `ActionListener` minimal di dalam panel form serta memanggil `manager.addCharacter(...)` dan pemicu `refreshList()` secara langsung dari lapisan `View`. Pendekatan ini dipilih agar alur form dan validasi berlapis dapat diuji cepat tanpa menambah lapisan *controller* terpisah terlebih dahulu. Pada tahap arsitektur berikutnya, koordinasi aksi dan pembaruan alur data akan dipindahkan agar tanggung jawab `View` tetap fokus pada tampilan dan interaksi antarmuka.

### 🔗 Link Google Docs Dokumen Analisis (Bagian D)
- **Dokumen Analisis**: [JavaVisual_TP14_253303621255_Dava Risqy Alfarizi Pasaribu](https://docs.google.com/document/d/1S6oV28DyIUz6lQ1v4o6BmJ43eQ_P4UyumTAK29y7hgU/edit?usp=sharing)