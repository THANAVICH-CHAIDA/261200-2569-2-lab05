// สายอาชีพโจมตี
class Warrior extends BaseCharacter implements Attacker {
    public Warrior(String name) {
        super(name, 150, 25, 10, 5.0); // ส่งค่าเริ่มต้นไปให้ BaseCharacter
    }

    @Override
    public void attack(Character target) {
        System.out.println(name + " ฟันดาบใส่ " + target.getName());
        target.takeDamage(attack);
    }

    @Override
    public void guard() {
        isGuarding = true;
        System.out.println(name + " ยกโล่ตั้งการ์ด!");
    }
}