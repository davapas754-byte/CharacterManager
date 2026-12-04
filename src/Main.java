import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {
    public static void main(String[] args) {
        // --- BAGIAN A: 3 Karakter + Demo Level Up ---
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

        // --- BAGIAN B: Karakter Baru, setMana(), & isAlive() ---
        System.out.println("\n=== Demo Ekstensi Fitur (Mana & isAlive) ===");
        Character c4 = new Character("Ezio", CharacterType.ROGUE);
        c4.setMana(150);

        System.out.println(c4);
        System.out.println("Apakah " + c4.getName() + " masih hidup? " + c4.isAlive());
    }
}