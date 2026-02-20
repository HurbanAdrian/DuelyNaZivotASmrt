package weapons;

import heroes.Hero;

public class Weapon {
    private double attackPower;
    private WeaponType weaponType;

    public Weapon(double attackPower, WeaponType weaponType) {
        this.attackPower = attackPower;
        this.weaponType = weaponType;
    }
    public double computeAttackPower(Hero oponent) {
        return this.getBaseAttackPower();
    }
    public double getBaseAttackPower() {
        return this.attackPower;
    }
    public WeaponType getWeaponType() {
        return this.weaponType;
    }
}
