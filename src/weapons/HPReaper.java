package weapons;

import heroes.Hero;
import heroes.HeroClass;

public class HPReaper extends Weapon {
    public HPReaper(double attackPower) {
        super(attackPower, WeaponType.HPREAPER);
    }

    @Override
    public double computeAttackPower(Hero oponent) {
        if (oponent.getHeroClass() == HeroClass.WARRIOR) {
            return (oponent.getHealthPoints() * 0.25);
        }
        return super.computeAttackPower(oponent);
    }
}
