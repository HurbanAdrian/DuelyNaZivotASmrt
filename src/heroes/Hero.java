package heroes;

public abstract class Hero {
    private double healthPoints;
    private double attackPower;
    private String name;
    private HeroClass heroClass;
    private double maxHP;

    public Hero(double healthPoints, double attackPower, String name, HeroClass heroClass) {
        this.healthPoints = healthPoints;
        this.attackPower = attackPower;
        this.name = name;
        this.heroClass = heroClass;
        this.maxHP = healthPoints;
    }

    protected double computeAttackPower(Hero oponent) {
        //vynasobit silou zbrane oponenta
        return this.getAttackPower();
    }

    public void performAttack(Hero oponent) {
        oponent.receiveAttack(this.computeAttackPower(oponent));
        System.out.println("Hero " + this.getName() + " attacked hero " + oponent.getName() + " and dealt " + this.computeAttackPower(oponent) + " damage leaving him " + oponent.getHealthPoints() + " HP.");

        if (!oponent.isAlive()) {
            //System.out.println(this.getName() + " was killed by " + oponent.getName());
            System.out.println("Hero " + oponent.getName() + " was killed by " + this.getName());
        }
    }

    public void receiveAttack(double damage) {
        this.healthPoints -= damage;
    }
    public boolean isAlive() {
        if (this.healthPoints > 0) {
            return true;
        }
        return false;
    }

    protected void setHealthPoints(double healthPoints) {
        //pre Ghoula?
        /*if (this.heroClass == HeroClass.GHOUL) {
            this.healthPoints = (this.maxHP * 0.9);
        }*/
        this.healthPoints = healthPoints;
    }
    public double getAttackPower() {
        return this.attackPower;
    }

    public double getHealthPoints() {
        return this.healthPoints;
    }
    public String getName() {
        return this.name;
    }
    public HeroClass getHeroClass() {
        return this.heroClass;
    }
    public double getMaxHP() {
        return this.maxHP;
    }
}
