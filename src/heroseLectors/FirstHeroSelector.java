package heroseLectors;

import hlavnyBalicek.HeroUnit;
import heroes.Hero;

public class FirstHeroSelector implements HeroForDuelSelector {
    @Override
    public Hero pickHero(HeroUnit heroUnit) {
        var premenna = heroUnit;
        if (!premenna.getListOfHeroes().get(0).isAlive()) {
            premenna.removeHero(premenna.getListOfHeroes().get(0));
        }
        return premenna.getListOfHeroes().get(0);
    }
}
