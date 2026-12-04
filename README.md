## TP12 — Character Manager Sprint #5 (Layout, UI Responsif & MVC)

### 📸 Screenshot Pengujian Resize (3 Screenshot)
1. **Ukuran Awal**: `[screenshots/sprint-5/Screenshot 2026-12-04 142803.png]`
2. **Jendela Dilebarkan**: `[screenshots/sprint-5/Screenshot 2026-12-04 142813.png]`
3. **Jendela Dikecilkan (Scrollbar Tampak)**: `[screenshots/sprint-5/Screenshot 2026-12-04 142856.png]`

### 📐 Struktur Panel Bersarang Aplikasi
`MainWindow` v0.5 memakai `BorderLayout` sebagai layout utama dengan empat wilayah aktif: `NORTH` memuat judul dan panel statistik `GridLayout(2, 2)`, `CENTER` memuat `JScrollPane` yang membungkus panel pembungkus (`BorderLayout` di posisi `NORTH`) berisi daftar kartu karakter berbasis `BoxLayout` vertikal, `EAST` memuat panel legenda role berbasis `BoxLayout.Y_AXIS` dengan `strut` dan `glue` dari `CharacterType.values()`, serta `SOUTH` memuat bar status dengan teks di kiri dan `"v0.5"` di kanan. Susunan panel bersarang ini membagi ruang secara modular agar tiap bagian menyesuaikan ukuran sesuai perannya saat ukuran jendela berubah.

### 🧩 Panel Tambahan & Layout yang Ditolak
- **Panel Tambahan (`GridLayout(2, 2)` di `NORTH`)**:
  - **Alasan**: Menampilkan empat ringkasan statistik karakter secara rapi dalam kisi 2 baris × 2 kolom yang seimbang dan mudah dibaca tanpa harus menyusun posisi koordinat secara manual.
- **Layout yang Ditolak**:
  - **`null` layout (`setLayout(null)`)**: Ditolak karena koordinat tetap membuat tampilan tidak adaptif terhadap perubahan ukuran jendela, skala DPI, atau panjang teks dinamis.
  - **`FlowLayout` untuk daftar utama**: Ditolak karena membungkus item ke baris baru secara tidak menentu saat lebar jendela diubah.

### 🔗 Link Google Docs Dokumen Analisis (Bagian D)
- **Dokumen Analisis**: [Link Google Docs Bagian D TP12](https://docs.google.com/document/d/1nnb9f6uehwdTCsZIky64nyBoEic2be0od0bThORZijs/edit?usp=sharing)