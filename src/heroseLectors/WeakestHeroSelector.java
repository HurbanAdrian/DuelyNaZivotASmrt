package heroseLectors;

import heroes.ArmedHero;
import hlavnyBalicek.HeroUnit;
import heroes.Hero;

public class WeakestHeroSelector implements HeroForDuelSelector {
    @Override
    public Hero pickHero(HeroUnit heroUnit) {
        Hero weakestHero = null;
        double weakestHeroAttackPower = Double.MAX_VALUE;
        for (Hero hero : heroUnit.getListOfHeroes()) {
            if (hero instanceof ArmedHero) {
                if (weakestHero == null || weakestHeroAttackPower > (((ArmedHero)hero).getAttackPower() * ((ArmedHero)hero).getWeapon().getBaseAttackPower()) && hero.isAlive()) {
                    weakestHero = hero;
                    weakestHeroAttackPower = (((ArmedHero)hero).getAttackPower() * ((ArmedHero)hero).getWeapon().getBaseAttackPower());
                }
            } else {
                if (weakestHero == null || weakestHero.getAttackPower() > hero.getAttackPower() && hero.isAlive()) {
                    weakestHero = hero;
                    weakestHeroAttackPower = hero.getAttackPower();
                }
            }

        }

        if (weakestHero != null) {

            if (!weakestHero.isAlive()) {
                heroUnit.removeHero(weakestHero);
            }
            return weakestHero;
        }
        return null;
    }
}
