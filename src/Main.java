import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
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

        System.out.println("\n=== Demo Ekstensi Fitur (Mana & isAlive) ===");
        Character c4 = new Character("Ezio", CharacterType.ROGUE);
        c4.setMana(150);

        System.out.println(c4);
        System.out.println("Apakah " + c4.getName() + " masih hidup? " + c4.isAlive());

        System.out.println("\n=== Sprint #2: CharacterManager & Validasi Duplikat ===");
        CharacterManager manager = new CharacterManager();

        System.out.println("Rata-rata level saat manager kosong: " + manager.getAverageLevel());

        System.out.println("Tambah Arthur: " + manager.addCharacter(c1));
        System.out.println("Tambah Merlin: " + manager.addCharacter(c2));
        System.out.println("Tambah Legolas: " + manager.addCharacter(c3));
        System.out.println("Tambah Ezio: " + manager.addCharacter(c4));

        Character duplicateArthur = new Character("Arthur", CharacterType.MAGE, 6, 100);
        System.out.println("c1.equals(duplicateArthur): " + c1.equals(duplicateArthur));
        try {
            System.out.println("Tambah duplikat 'Arthur': " + manager.addCharacter(duplicateArthur));
        } catch (IllegalArgumentException ex) {
            System.out.println("Ditolak Model (duplikat): " + ex.getMessage());
        }
        System.out.println("Total karakter terdaftar: " + manager.getCount());

        System.out.println("Cari 'Merlin': " + manager.findByName("Merlin"));
        System.out.println("Hapus 'Legolas': " + manager.removeCharacterByName("Legolas"));
        System.out.println("Total karakter setelah hapus 'Legolas': " + manager.getCount());

        System.out.println("\n=== Sprint #2: Eksperimen Salinan getAllCharacters() ===");
        ArrayList<Character> salinanList = manager.getAllCharacters();
        int jumlahSebelumClear = salinanList.size();
        salinanList.clear();
        System.out.println("Ukuran list salinan setelah di-clear(): " + salinanList.size());
        System.out.println("Ukuran list asli di manager (tetap " + jumlahSebelumClear + "): " + manager.getCount());

        System.out.println("\n=== Sprint #2: Mini-Challenge ===");
        System.out.println("Rata-rata level karakter: " + manager.getAverageLevel());

        Character c5 = new Character("Morgana", CharacterType.MAGE, 4, 180);
        manager.addCharacter(c5);

        ArrayList<Character> daftarMage = new ArrayList<>();
        for (Character ch : manager.getAllCharacters()) {
            if (ch.getType() == CharacterType.MAGE) {
                daftarMage.add(ch);
            }
        }
        System.out.println("Jumlah karakter bertipe MAGE: " + daftarMage.size());
        for (Character mage : daftarMage) {
            System.out.println(" - " + mage);
        }

        System.out.println("\n=== Sprint #2: Fitur Analitik findStrongest() ===");
        System.out.println("Karakter terkuat (attackPower tertinggi): " + manager.findStrongest());

        // --- SPRINT #5 (TP12): Minimal 8 Karakter Variasi Level & Role ---
        c4.setLevel(1);
        Character c6 = new Character("Sylvanas", CharacterType.ARCHER, 5, 110);
        Character c7 = new Character("Garrus", CharacterType.WARRIOR, 6, 70);
        Character c8 = new Character("Valkyrie", CharacterType.ROGUE, 4, 130);
        Character c9 = new Character("Alarak", CharacterType.MAGE, 2, 160);

        manager.addCharacter(c6);
        manager.addCharacter(c7);
        manager.addCharacter(c8);
        manager.addCharacter(c9);

        // --- SPRINT #6 (TP14): Verifikasi isNameTaken() & Aturan Domain Model ---
        System.out.println("\n=== Sprint #6 (TP14): Cek isNameTaken() & Validasi Model ===");
        System.out.println("Apakah nama 'arthur' sudah terpakai? " + manager.isNameTaken("arthur"));
        System.out.println("Apakah nama 'Kael' sudah terpakai? " + manager.isNameTaken("Kael"));

        try {
            Character invalidMage = new Character("ArchmageX", CharacterType.MAGE, 75, 200);
            manager.addCharacter(invalidMage);
        } catch (IllegalArgumentException ex) {
            System.out.println("Validasi Model (MAGE > 60): " + ex.getMessage());
        }

        try {
            Character invalidLevel = new Character("LowLv", CharacterType.WARRIOR, 0, 50);
            manager.addCharacter(invalidLevel);
        } catch (IllegalArgumentException ex) {
            System.out.println("Validasi Model (Level < 1): " + ex.getMessage());
        }

        System.out.println("\n=== Sprint #6 (TP14): Meluncurkan MainWindow v0.6 ===");
        System.out.println("Total karakter awal di MainWindow: " + manager.getCount());

        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow(manager);
            mainWindow.setVisible(true);
        });
    }
}