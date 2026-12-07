public class Lab05 {
    public static void main(String[] args) {
        Warrior arthur = new Warrior("Arthur");
        Wizard merlin = new Wizard("Merlin");

        PowerRing ring = new PowerRing("แหวนพลัง", 15, 5);
        SwiftBoots boots = new SwiftBoots("รองเท้าวิ่งไว", 3.5);

        // 1. ใส่ของ
        arthur.equip(ring);
        merlin.equip(boots);
        System.out.println("---");

        // 2. ต่อสู้
        arthur.guard();
        merlin.castSpell(arthur); // Arthur ตั้งการ์ดอยู่ ดาเมจจะลดครึ่งนึง
        System.out.println("---");

        arthur.attack(merlin);    // Arthur ตีแรงขึ้นเพราะใส่แหวน
        merlin.heal();
        System.out.println("---");

        // 3. ถอดของแล้วลองตีใหม่
        arthur.unequip(ring);
        arthur.attack(merlin);
    }
}