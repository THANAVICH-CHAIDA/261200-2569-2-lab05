// สายอาชีพใช้เวทมนตร์
class Wizard extends BaseCharacter implements Mage {
    private int mana = 100;

    public Wizard(String name) {
        super(name, 100, 10, 5, 6.0);
    }

    @Override
    public int getMana() { return mana; }

    @Override
    public void castSpell(Character target) {
        if (mana >= 25) {
            mana = mana - 25;
            System.out.println(name + " ร่ายเวทใส่ " + target.getName() + " (MP เหลือ: " + mana + ")");
            target.takeDamage(attack * 3);
        } else {
            System.out.println(name + " MP ไม่พอ!");
        }
    }

    @Override
    public void heal() {
        hp = hp + 30;
        mana = mana + 20;
        System.out.println(name + " ใช้เวทฮีล! (HP: " + hp + ", MP: " + mana + ")");
    }
}