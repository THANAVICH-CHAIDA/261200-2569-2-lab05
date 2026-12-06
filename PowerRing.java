class PowerRing extends BaseAccessory implements StatBoostAccessory {
    private int atkBonus;
    private int defBonus;

    public PowerRing(String name, int atkBonus, int defBonus) {
        super(name);
        this.atkBonus = atkBonus;
        this.defBonus = defBonus;
    }

    @Override
    public int getAttackBonus() { return atkBonus; }

    @Override
    public int getDefenseBonus() { return defBonus; }

    @Override
    public void applyEffect(Character wearer) { //wearer ถูกรับเข้ามาในฐานะที่เป็นชนิดข้อมูล Character (Interface) ซึ่งใน Interface Character มีประกาศไว้แค่ getName(), getHP()มันไม่มีตัวแปร attack กับ defense
        BaseCharacter c = (BaseCharacter) wearer; //เราจึงต้องแปลงwearer จากชนิด Character ให้กลับไปเป็น BaseCharacter ก่อน ด้วยคำสั่ง (BaseCharacter) wearer
        c.attack += atkBonus;
        c.defense += defBonus;
    }

    @Override
    public void removeEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.attack -= atkBonus;
        c.defense -= defBonus;
    }
}