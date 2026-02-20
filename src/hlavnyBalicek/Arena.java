package hlavnyBalicek;

import heroseLectors.HeroForDuelSelector;
import heroes.Hero;

public class Arena {
    private HeroUnit heroUnit1;
    private HeroUnit heroUnit2;
    private HeroForDuelSelector duelSelector;
    private boolean humanStarts = true;

    public Arena(HeroUnit heroUnit1, HeroUnit heroUnit2, HeroForDuelSelector duelSelector) {

        this.heroUnit1 = heroUnit1;
        this.heroUnit2 = heroUnit2;
        this.duelSelector = duelSelector;
    }

    public void performDuel() {
        System.out.println("Starting duel between units:");
        System.out.println(this.heroUnit1.getName());
        System.out.println(this.heroUnit2.getName());
        while (this.heroUnit1.numberOfHeroesAlive() > 0 && this.heroUnit2.numberOfHeroesAlive() > 0) {
            Hero hero1 = this.duelSelector.pickHero(this.heroUnit1);
            Hero hero2 = this.duelSelector.pickHero(this.heroUnit2);
            if (hero1 == null || hero2 == null) {
                break;
            }
            if (this.humanStarts) {
                hero1.performAttack(hero2);
                if (hero2.isAlive()) {
                    hero2.performAttack(hero1);
                }

                if (hero1.getHealthPoints() <= 0 || hero2.getHealthPoints() <= 0) {
                    this.humanStarts = false;
                }
            } else {
                hero2.performAttack(hero1);
                if (hero1.isAlive()) {
                    hero1.performAttack(hero2);
                }

                if (hero1.getHealthPoints() <= 0 || hero2.getHealthPoints() <= 0) {
                    this.humanStarts = true;
                }

            }
            /*if (humanStarted && !isDuelFinished) {
                hero1.performAttack(hero2);
                hero2.performAttack(hero1);
                if (hero1.getHealthPoints() <= 0 || hero2.getHealthPoints() <= 0) {
                    isDuelFinished = true;
                    humanStarted = false;
                } else {
                    isDuelFinished = false;
                }

            } else if (!humanStarted && !isDuelFinished) {
                hero2.performAttack(hero1);
                hero1.performAttack(hero2);
                if (hero1.getHealthPoints() <= 0 || hero2.getHealthPoints() <= 0) {
                    isDuelFinished = true;
                    humanStarted = true;
                } else {
                    isDuelFinished = false;
                }
            }*/
        }


        if (this.heroUnit1.numberOfHeroesAlive() <= 0) {
            System.out.println("Winning unit is: " + this.heroUnit2.getName());
        } else if (this.heroUnit2.numberOfHeroesAlive() <= 0) {
            System.out.println("Winning unit is: " + this.heroUnit1.getName());
        }
    }
}
