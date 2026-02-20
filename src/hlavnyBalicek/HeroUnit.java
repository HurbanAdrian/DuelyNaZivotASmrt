package hlavnyBalicek;

import heroes.Hero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HeroUnit {
    private String name;
    private ArrayList<Hero> zoznamHrdinov;
    public HeroUnit(String name) {
        this.name = name;
        this.zoznamHrdinov = new ArrayList<>();

    }

    public List<Hero> getListOfHeroes() {
        return Collections.unmodifiableList(this.zoznamHrdinov);
    }

    public void removeHero(Hero hero) {
        this.zoznamHrdinov.remove(hero);
    }

    public int numberOfHeroesAlive() {
        int pocet = 0;
        for (Hero hero : this.zoznamHrdinov) {
            if (hero.isAlive()) {
                pocet++;
            }
        }
        return pocet;
    }

    public void recruitHero(Hero hero) {
        this.zoznamHrdinov.add(hero);
    }
    public String getName() {
        return this.name;
    }
}
