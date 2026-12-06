abstract class BaseCharacter implements Character {
    protected String name; //ต้องเผื่อแผ่ให้คลาสลูก
    protected int hp;
    protected int attack;
    protected int defense;
    protected double speed;
    protected boolean isGuarding = false;

    public BaseCharacter(String name, int hp, int attack, int defense, double speed) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    @Override
    public String getName() { return name; }

    @Override
    public int getHP() { return hp; }

    @Override
    public void takeDamage(int amount) {
        int damage = amount - defense;
        if (damage < 1) damage = 1; // โดนอย่างน้อย 1 เสมอ

        if (isGuarding) {
            damage = damage / 2; // ตั้งการ์ดลดดาเมจครึ่งนึง
            isGuarding = false;
            System.out.println(name + " ตั้งการ์ด! ลดความเสียหายลงครึ่งหนึ่ง");
        }

        hp = hp - damage;
        if (hp < 0) hp = 0;
        System.out.println(name + " โดนดาเมจ " + damage + " (HP เหลือ: " + hp + ")");
    }

    @Override
    public void equip(Accessory item) {
        System.out.println(name + " สวมใส่ " + item.getItemName());
        item.applyEffect(this);
    }

    @Override
    public void unequip(Accessory item) {
        System.out.println(name + " ถอด " + item.getItemName());
        item.removeEffect(this);
    }
}