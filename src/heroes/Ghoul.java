package heroes;

public class Ghoul extends Hero {
    private boolean razZomrel = false;
    public Ghoul(double healthPoints, double attackPower, String name) {
        super(healthPoints, attackPower, name, HeroClass.GHOUL);
    }

    @Override
    protected double computeAttackPower(Hero oponent) {
        return super.computeAttackPower(oponent);
    }

    public void receiveAttack(double attackPower) {
        super.receiveAttack(attackPower);
        if (!isAlive() && !this.razZomrel) {
            this.razZomrel = true;
            this.setHealthPoints(this.getMaxHP() * 0.9);
            System.out.println("Ghoul " + this.getName() + " was ressurected with " + this.getHealthPoints() + " HP");
        }
    }
}
