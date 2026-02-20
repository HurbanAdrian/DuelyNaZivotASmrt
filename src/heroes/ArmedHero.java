package heroes;

import weapons.Weapon;

public class ArmedHero extends Hero {
    private Weapon weapon;

    public ArmedHero(double healthPoints, double attackPower, String name, Weapon weapon, HeroClass heroClass) {
        super(healthPoints, attackPower, name, heroClass);
        this.weapon = weapon;
    }

    @Override
    protected double computeAttackPower(Hero oponent) {
        /*if (this.getWeapon().getWeaponType() == WeaponType.HOLYHANDGRENADE) {
            return super.computeAttackPower(oponent) * 2 * this.weapon.getBaseAttackPower();
        }*/
        return super.computeAttackPower(oponent) * this.weapon.computeAttackPower(oponent);
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

}
