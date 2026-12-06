// คลาสแม่ของอุปกรณ์เสริม
abstract class BaseAccessory implements Accessory {
    protected String name;

    public BaseAccessory(String name) {
        this.name = name;
    }

    @Override
    public String getItemName() {
        return name;
    }
}