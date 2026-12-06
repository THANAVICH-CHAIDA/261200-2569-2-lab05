// อุปกรณ์ช่วยการเคลื่อนที่
class SwiftBoots extends BaseAccessory implements MobilityAccessory {
    private double speedBonus;

    public SwiftBoots(String name, double speedBonus) {
        super(name);
        this.speedBonus = speedBonus;
    }

    @Override
    public double getSpeedBonus() { return speedBonus; }

    @Override
    public void applyEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed += speedBonus;
    }

    @Override
    public void removeEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed -= speedBonus;
    }
}