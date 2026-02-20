package weapons;

import heroes.Hero;

public class HolyHandGranade extends Weapon {
    public HolyHandGranade(double attackPower) {
        super(attackPower, WeaponType.HOLYHANDGRENADE);
    }

    @Override
    public double computeAttackPower(Hero oponent) {
        if (oponent.getHeroClass().isUndead()) {
            return (super.computeAttackPower(oponent) * 2);
        }
        return super.computeAttackPower(oponent);
    }
}
