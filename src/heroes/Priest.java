package heroes;

import weapons.Weapon;
import weapons.WeaponType;

public class Priest extends ArmedHero {
    public Priest(double healthPoints, double attackPower, String name, Weapon weapon) {
        super(healthPoints, attackPower, name, weapon, HeroClass.PRIEST);
    }

    @Override
    protected double computeAttackPower(Hero oponent) {
        if (this.getWeapon().getWeaponType() == WeaponType.STAFF) {
            return super.computeAttackPower(oponent) * 10;
        }
        return super.computeAttackPower(oponent);
    }
}
