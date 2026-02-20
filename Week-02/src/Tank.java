public class Tank implements Cloneable {
    private final String armorType;
    private final String primaryWeapon;
    private final int healthPoints;
    private final double movementSpeed;
    private final String camouflageColor;

    Tank(TankBuilder builder) {
        this.armorType = builder.armorType;
        this.primaryWeapon = builder.primaryWeapon;
        this.healthPoints = builder.healthPoints;
        this.movementSpeed = builder.movementSpeed;
        this.camouflageColor = builder.camouflageColor;
    }

    private Tank(Tank other) {
        this.armorType = other.armorType;
        this.primaryWeapon = other.primaryWeapon;
        this.healthPoints = other.healthPoints;
        this.movementSpeed = other.movementSpeed;
        this.camouflageColor = other.camouflageColor;
    }
    @SuppressWarnings("MethodDoesntCallSuperMethod")
    @Override
    public Tank clone() {
        return new Tank(this);
    }

    public String getStats() {
        return "Armor: " + armorType + " | Weapon: " + primaryWeapon +
                " | HP: " + healthPoints + " | Speed: " + movementSpeed +
                " | Camo: " + camouflageColor;
    }

}
