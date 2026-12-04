import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // --- BAGIAN A (Sprint #1): 3 Karakter + Demo Level Up ---
        Character c1 = new Character("Arthur", CharacterType.WARRIOR);
        Character c2 = new Character("Merlin", CharacterType.MAGE, 3, 120);
        Character c3 = new Character("Legolas", CharacterType.ARCHER, 2, 80);

        System.out.println("=== Daftar Karakter Awal ===");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        System.out.println("\n=== Demo Level Up (Arthur naik ke Level 5) ===");
        c1.setLevel(5);
        System.out.println(c1);

        // --- BAGIAN B (Sprint #1): Karakter Baru, setMana(), & isAlive() ---
        System.out.println("\n=== Demo Ekstensi Fitur (Mana & isAlive) ===");
        Character c4 = new Character("Ezio", CharacterType.ROGUE);
        c4.setMana(150);

        System.out.println(c4);
        System.out.println("Apakah " + c4.getName() + " masih hidup? " + c4.isAlive());

        // --- SPRINT #2 — BAGIAN A: CharacterManager, Duplikat & Salinan List ---
        System.out.println("\n=== Sprint #2: CharacterManager & Validasi Duplikat ===");
        CharacterManager manager = new CharacterManager();

        // Uji getAverageLevel saat list masih kosong (hindari pembagian nol)
        System.out.println("Rata-rata level saat manager kosong: " + manager.getAverageLevel());

        System.out.println("Tambah Arthur: " + manager.addCharacter(c1));
        System.out.println("Tambah Merlin: " + manager.addCharacter(c2));
        System.out.println("Tambah Legolas: " + manager.addCharacter(c3));
        System.out.println("Tambah Ezio: " + manager.addCharacter(c4));

        // Uji penolakan nama duplikat (mengandalkan equals() berdasarkan nama)
        Character duplicateArthur = new Character("Arthur", CharacterType.MAGE, 6, 100);
        System.out.println("c1.equals(duplicateArthur): " + c1.equals(duplicateArthur));
        System.out.println("Tambah duplikat 'Arthur': " + manager.addCharacter(duplicateArthur));
        System.out.println("Total karakter terdaftar: " + manager.getTotalCharacters());

        // Uji findByName & removeCharacter
        System.out.println("Cari 'Merlin': " + manager.findByName("Merlin"));
        System.out.println("Hapus 'Legolas': " + manager.removeCharacter("Legolas"));
        System.out.println("Total karakter setelah hapus 'Legolas': " + manager.getTotalCharacters());

        // Eksperimen getAllCharacters() mengembalikan salinan, bukan referensi asli
        System.out.println("\n=== Sprint #2: Eksperimen Salinan getAllCharacters() ===");
        ArrayList<Character> salinanList = manager.getAllCharacters();
        int jumlahSebelumClear = salinanList.size();
        salinanList.clear();
        System.out.println("Ukuran list salinan setelah di-clear(): " + salinanList.size());
        System.out.println("Ukuran list asli di manager (tetap " + jumlahSebelumClear + "): " + manager.getTotalCharacters());

        // --- SPRINT #2 — BAGIAN B: Mini-Challenge (getAverageLevel & findByType) ---
        System.out.println("\n=== Sprint #2: Mini-Challenge ===");
        System.out.println("Rata-rata level karakter: " + manager.getAverageLevel());

        Character c5 = new Character("Morgana", CharacterType.MAGE, 4, 180);
        manager.addCharacter(c5);

        ArrayList<Character> daftarMage = manager.findByType(CharacterType.MAGE);
        System.out.println("Jumlah karakter bertipe MAGE: " + daftarMage.size());
        for (Character mage : daftarMage) {
            System.out.println(" - " + mage);
        }

        // --- SPRINT #2 — BAGIAN C: Fitur Analitik Sendiri (findStrongest) ---
        System.out.println("\n=== Sprint #2: Fitur Analitik findStrongest() ===");
        System.out.println("Karakter terkuat (attackPower tertinggi): " + manager.findStrongest());

        // --- SPRINT #3 (TP8): Penambahan Karakter (Minimal 5 Total) & MainWindow ---
        // Saat ini di manager ada 4 karakter (Arthur lv.5, Merlin lv.3, Ezio lv.1, Morgana lv.4).
        // Tambahkan 2 karakter baru agar total minimal 5 karakter (menjadi 6 karakter).
        Character c6 = new Character("Sylvanas", CharacterType.ARCHER, 4, 110);
        Character c7 = new Character("Garrus", CharacterType.WARRIOR, 3, 70);
        manager.addCharacter(c6);
        manager.addCharacter(c7);

        System.out.println("\n=== Sprint #3 (TP8): Meluncurkan MainWindow ===");
        System.out.println("Total karakter di MainWindow: " + manager.getTotalCharacters());

        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow(manager);
            mainWindow.setVisible(true);

            // Opsional untuk screenshot Bagian B poin 3 ("sesudah data diubah"):
            // Buka komentar di bawah ini lalu jalankan ulang untuk melihat statistik rata-rata level berubah:
            // c2.setLevel(8);
            // manager.addCharacter(new Character("Valkyrie", CharacterType.ROGUE, 7, 130));
            // mainWindow.refreshView();
        });
    }
}