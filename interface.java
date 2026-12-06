//ตัวละคร
interface Character {
    String getName();
    int getHP();
    void takeDamage(int amount);
    void equip(Accessory item);
    void unequip(Accessory item);
}
//อาชีพ
interface Attacker extends Character {
    void attack(Character target);
    void guard();
}

interface Mage extends Character {
    int getMana();
    void castSpell(Character target);
    void heal();
}

//อุปกรณ์เสริม
interface Accessory {
    String getItemName();
    void applyEffect(Character wearer);
    void removeEffect(Character wearer);
}
//ของสวมใส่
interface StatBoostAccessory extends Accessory {
    int getAttackBonus();
    int getDefenseBonus();
}

interface MobilityAccessory extends Accessory {
    double getSpeedBonus();
}