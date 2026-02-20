public class TankBuilder {
    String armorType;
    String primaryWeapon;
    int healthPoints;
    double movementSpeed;
    String camouflageColor;

    public TankBuilder setArmorType(String armorType) {
        this.armorType = armorType;
        return this;
    }

    public TankBuilder setPrimaryWeapon(String primaryWeapon) {
        this.primaryWeapon = primaryWeapon;
        return this;
    }

    public TankBuilder setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
        return this;
    }

    public TankBuilder setMovementSpeed(double movementSpeed) {
        this.movementSpeed = movementSpeed;
        return this;
    }

    public TankBuilder setCamouflageColor(String camouflageColor) {
        this.camouflageColor = camouflageColor;
        return this;
    }

    public Tank build() {
        return new Tank(this);
    }
}
